import com.dxc.ant2maven.analyzer.AnalysisPipeline;
import com.dxc.ant2maven.ant.AntProjectLoader;
import com.dxc.ant2maven.maven.MavenProject;
import com.dxc.ant2maven.maven.MavenProjectBuilder;
import com.dxc.ant2maven.maven.PomWriter;
import com.dxc.ant2maven.model.AntProject;
import com.dxc.ant2maven.migration.MigrationModel;

import java.io.File;

public static void main(String[] args) throws Exception {

    File buildFile = new File(args[0]);

    AntProject project =
            new AntProjectLoader().load(buildFile);

    MigrationModel migration =
            new AnalysisPipeline().analyze(project);

    MavenProject mavenProject =
            new MavenProjectBuilder().build(migration);

    new PomWriter().print(mavenProject);
}