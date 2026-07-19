package com.dxc.ant2maven.ant.xml;

import com.dxc.ant2maven.util.XmlUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;

import java.io.File;

public class AntXmlLoader {

    private static final Logger LOG =
            LoggerFactory.getLogger(AntXmlLoader.class);

    public AntXml load(File file) throws Exception {

        LOG.info("Loading XML {}", file);

        Document document = XmlUtils.load(file);

        LOG.info("Root element = {}",
                document.getDocumentElement().getNodeName());

        return new AntXml(file, document);
    }

}