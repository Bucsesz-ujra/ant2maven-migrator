package com.dxc.ant2maven.analyzer;

import com.dxc.ant2maven.analyzer.task.TaskAnalyzer;

public abstract class AbstractTaskAnalyzer implements TaskAnalyzer {

    @Override
    public String getTaskName() {
        return getSupportedTask();
    }

    protected abstract String getSupportedTask();
}
