package com.dxc.ant2maven.parser;

import com.dxc.ant2maven.model.AntFileSet;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class FileSetParser implements XmlElementParser {

    @Override
    public AntFileSet parse(Element element) {

        AntFileSet fs = new AntFileSet();

        fs.setDir(element.getAttribute("dir"));

        if (element.hasAttribute("includes")) {
            fs.getIncludes().add(element.getAttribute("includes"));
        }

        if (element.hasAttribute("excludes")) {
            fs.getExcludes().add(element.getAttribute("excludes"));
        }

        NodeList children = element.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {

            Node node = children.item(i);

            if (node.getNodeType() != Node.ELEMENT_NODE) {
                continue;
            }

            Element child = (Element) node;

            switch (child.getTagName()) {

                case "include":
                    fs.getIncludes().add(child.getAttribute("name"));
                    break;

                case "exclude":
                    fs.getExcludes().add(child.getAttribute("name"));
                    break;
            }
        }

        return fs;
    }
}