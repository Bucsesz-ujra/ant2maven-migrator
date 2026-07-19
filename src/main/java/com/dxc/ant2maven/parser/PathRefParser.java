package com.dxc.ant2maven.parser;

import com.dxc.ant2maven.model.AntPathRef;
import org.w3c.dom.Element;

public class PathRefParser implements XmlElementParser {

    @Override
    public AntPathRef parse(Element element) {

        AntPathRef ref = new AntPathRef();

        ref.setRefId(element.getAttribute("refid"));

        return ref;
    }
}