package com.dxc.ant2maven.maven;

public class PomWriter {

    public void print(MavenProject project) {

        System.out.println();
        System.out.println("====================================");
        System.out.println("GENERATED POM");
        System.out.println("====================================");

        System.out.println("<project>");

        System.out.println("  <groupId>"
                + project.getGroupId()
                + "</groupId>");

        System.out.println("  <artifactId>"
                + project.getArtifactId()
                + "</artifactId>");

        System.out.println("  <version>"
                + project.getVersion()
                + "</version>");

        System.out.println("  <packaging>"
                + project.getPackaging()
                + "</packaging>");

        System.out.println();

        System.out.println("  <build>");
        System.out.println("    <plugins>");

        for (MavenPlugin plugin : project.getPlugins()) {

            System.out.println("      <plugin>");

            System.out.println("        <groupId>"
                    + plugin.getGroupId()
                    + "</groupId>");

            System.out.println("        <artifactId>"
                    + plugin.getArtifactId()
                    + "</artifactId>");

            System.out.println("        <version>"
                    + plugin.getVersion()
                    + "</version>");

            System.out.println("      </plugin>");
        }

        System.out.println("    </plugins>");
        System.out.println("  </build>");

        System.out.println("</project>");
    }
}