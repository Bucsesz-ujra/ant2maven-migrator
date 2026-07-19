package com.dxc.ant2maven.migration;

import com.dxc.ant2maven.model.BuildTask;

public class TaskClassifier {

    public TaskType classify(BuildTask task) {

        return switch (task.getName()) {

            case "javac" -> TaskType.COMPILE;
            case "copy" -> TaskType.COPY;
            case "jar" -> TaskType.JAR;
            case "war" -> TaskType.WAR;
            case "delete" -> TaskType.DELETE;
            case "mkdir" -> TaskType.MKDIR;
            case "property" -> TaskType.PROPERTY;
            case "xmlbean" -> TaskType.XMLBEANS;

            case "jwsc",
                 "clientgen",
                 "servicegen" -> TaskType.WEBSERVICE;

            case "wlappc",
                 "wldeploy" -> TaskType.WEBLOGIC;

            default -> TaskType.UNKNOWN;
        };
    }
}