# TScript34/P0010 - Common Java Interfaces

This contains the IndirectValue interface and IndirectValueTag catalog of tags,
as well as some functional interfaces, some of which are equivalent
to those defined by later (than 1.6) JDKs:
https://docs.oracle.com/javase/8/docs/api/java/util/function/package-tree.html

## Building

For local development/testing against `-SNAPSHOT` versions,
`mvn install` should be sufficient.

## Publishing To Maven Central

This is where things get fiddly.

I have two machines:
- JDK 1.6 machine :: Old Raspberry Pi with JDK 1.6 installed
- Maven machine   :: Runs Maven and signing tools

1. Bump version to an even, non-SNAPSHOT one, e.g. from `0.0.401-SNAPSHOT` to `0.0.402`.
2. Check out on the JDK 1.6 machine, run `make`
3. Copy `target/classes` back to to the Maven machine
4. On the Maven machine, `mvn -Dmaven.main.skip deploy`
   - The `-Dmaven.main.skip` should prevent Maven from rebuilding the classes
     that you painstakingly build using an older JDK.
   - If all goes well, this will have used TScript34-P0018
     to generate `target/tscript34-p0010-${version}-package.zip`
     (where `${version}` is replaced by the version from pom.xml).
5. Go to https://central.sonatype.com/publishing/deployments and
   click 'Publish Component'.
   - For the name, use `tscript34-p0010-${version}` (i.e. the basename of the JAR file)
   - Description: whatever; maybe some change notes
   - It should start 'Validting' automatically, and if all goes well,
     the status should change to 'Validated'.
   - Click 'Publish'.  The status should change to 'Publishing'
     for a while, and, if all goes well, 'Published'.

Once published, you should be able to pull it in
as a dependency from other projects.

This could be better-automated,
especially the send-to-another-machine-for-compiling bit.
I've made a proof-of-concept Maven plugin and this should
actually be relatively straightforward.

See also: https://github.com/TOGoS/TScript34-P0018

## Suggested changes

### TODO Separate POM from build steps (M4909T-286)

- pom.xml :: project metadata, what gets published
- build.pom.xml :: `<build>` stuff, etc, possibly test dependencies can go in here

This way the published info doesn't need to be polluted with
details about our goofy build process, and maybe even the
test-only dependencies won't need to be dependencies of the published package.
