package com.dxc.ant2maven.parser;

import com.dxc.ant2maven.model.AntPathElement;
import org.w3c.dom.Element;

public class PathElementParser implements XmlElementParser {

    @Override
    public AntPathElement parse(Element element) {

        AntPathElement pe = new AntPathElement();

        if (element.hasAttribute("location")) {
            pe.setLocation(element.getAttribute("location"));
        }
        else if (element.hasAttribute("path")) {
            pe.setLocation(element.getAttribute("path"));
        }

        return pe;
    }
}