package com.dxc.ant2maven.parser;

import com.dxc.ant2maven.model.BuildTarget;
import com.dxc.ant2maven.model.BuildTask;
import org.w3c.dom.*;

public class TargetParser {

    public BuildTarget parse(Element targetElement) {

        BuildTarget target = new BuildTarget();

        target.setName(targetElement.getAttribute("name"));

        if (targetElement.hasAttribute("description")) {
            target.setDescription(targetElement.getAttribute("description"));
        }

        if (targetElement.hasAttribute("depends")) {

            String depends = targetElement.getAttribute("depends");

            for (String dep : depends.split(",")) {
                target.getDependencies().add(dep.trim());
            }
        }

        NodeList children = targetElement.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {

            Node node = children.item(i);

            if (node.getNodeType() != Node.ELEMENT_NODE)
                continue;

            target.getTasks().add(parseTask((Element) node));

        }

        return target;
    }

    private BuildTask parseTask(Element element) {

        BuildTask task = new BuildTask();

        task.setName(element.getTagName());

        NamedNodeMap attrs = element.getAttributes();

        for (int i = 0; i < attrs.getLength(); i++) {

            Attr attr = (Attr) attrs.item(i);

            task.getAttributes().put(attr.getName(), attr.getValue());
        }

        NodeList children = element.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {

            Node child = children.item(i);

            if (child.getNodeType() != Node.ELEMENT_NODE)
                continue;

            task.getChildren().add(parseTask((Element) child));
        }

        return task;
    }

}