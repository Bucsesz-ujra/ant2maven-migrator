package com.dxc.ant2maven.parser;

import com.dxc.ant2maven.model.AntPathEntry;
import org.w3c.dom.Element;

public interface XmlElementParser {

    AntPathEntry parse(Element element);

}