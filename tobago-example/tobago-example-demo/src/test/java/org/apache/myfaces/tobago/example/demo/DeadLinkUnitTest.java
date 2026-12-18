/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package org.apache.myfaces.tobago.example.demo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.IOException;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class DeadLinkUnitTest {

  private static final Path WEBAPP = Paths.get("src/main/webapp");
  private static final Path IGNORED = WEBAPP.resolve("content/400-general-example/290-error/x-error-in-syntax.xhtml");

  @Test
  public void testLinks() throws IOException, ParserConfigurationException, SAXException {
    final List<Path> files;
    try (Stream<Path> stream = Files.walk(WEBAPP)) {
      files = stream.filter(p -> p.toString().endsWith(".xhtml") && !p.equals(IGNORED)).sorted().toList();
    }
    Assertions.assertFalse(files.isEmpty(), "No XHTML files found in " + WEBAPP.toAbsolutePath());

    final SAXParserFactory factory = SAXParserFactory.newInstance();
    factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
    final List<String> errors = new ArrayList<>();
    for (final Path file : files) {
      final SAXParser parser = factory.newSAXParser();
      try {
        parser.parse(new InputSource(new StringReader(Files.readString(file))), new DeadLinkHandler(file, errors));
      } catch (final SAXException e) {
        errors.add(WEBAPP.relativize(file) + ": parse error: " + e.getMessage());
      }
    }

    Assertions.assertTrue(errors.isEmpty(), errors.size() + " invalid link(s) found:\n" + String.join("\n", errors));
  }

  private static final class DeadLinkHandler extends DefaultHandler {

    private static final String CONTEXT_PATH_EL = "#{request.contextPath}";
    private static final Pattern SCHEME = Pattern.compile("^[a-zA-Z][a-zA-Z0-9+.-]*:.*");

    private final Path file;
    private final List<String> errors;
    private Locator locator;

    private DeadLinkHandler(final Path file, final List<String> errors) {
      this.file = file;
      this.errors = errors;
    }

    @Override
    public void setDocumentLocator(final Locator documentLocator) {
      this.locator = documentLocator;
    }

    @Override
    public void startElement(
        final String uri, final String localName, final String qName, final Attributes attributes) {
      for (int i = 0; i < attributes.getLength(); i++) {
        final String name = attributes.getQName(i);
        if ("href".equals(name) || "link".equals(name) || "outcome".equals(name)) {
          final String value = attributes.getValue(i).trim();
          final int indexOfQ = value.indexOf("?");
          final String path = indexOfQ >= 0 ? value.substring(0, indexOfQ) : value;

          if (path.startsWith("http")) {
            return; //ignore external URLs
          } else if ((path.contains(CONTEXT_PATH_EL) && path.substring(CONTEXT_PATH_EL.length()).contains("#{"))
              || (!path.contains(CONTEXT_PATH_EL) && path.contains("#{"))) {
            return; // ignore URL from controller
          } else if ("href".equals(name)) {
            if (path.equals("#")) {
              return; //this is valid
            } else if (path.startsWith("/")) {
              error("href", value, "must start with " + CONTEXT_PATH_EL);
            } else {
              final Path target = path.startsWith(CONTEXT_PATH_EL + "/")
                  ? WEBAPP.resolve(path.substring(CONTEXT_PATH_EL.length() + 1))
                  : file.getParent().resolve(path);
              if (!Files.exists(target.normalize())) {
                error("href", value, "target does not exist");
              }
            }
          } else if ("link".equals(name)) {
            if (path.startsWith("/")) {
              error("link", value, "must start with " + CONTEXT_PATH_EL);
            } else {
              final Path target = path.startsWith(CONTEXT_PATH_EL + "/")
                  ? WEBAPP.resolve(path.substring(CONTEXT_PATH_EL.length() + 1))
                  : file.getParent().resolve(path);
              if (!Files.exists(target.normalize())) {
                error("link", value, "target does not exist");
              }
            }
          } else if ("outcome".equals(name)) {
            if (path.startsWith(CONTEXT_PATH_EL)) {
              error("outcome", value, "must not contain " + CONTEXT_PATH_EL);
            } else {
              final Path target = WEBAPP.resolve(path.substring(1));
              if (!Files.exists(target.normalize())) {
                error("outcome", value, "target does not exist");
              }
            }
          }
        }
      }
    }

    private void error(final String name, final String value, final String message) {
      errors.add(WEBAPP.relativize(file) + ":" + locator.getLineNumber() + ": " + name + "=\"" + value + "\" "
          + message);
    }
  }
}
