package com.dxc.ant2maven.model;

public sealed interface ClasspathEntry
        permits PathRefEntry, FileSetEntry, JarEntry {
}