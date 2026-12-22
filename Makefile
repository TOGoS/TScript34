.PHONY: default
default: target/classes.built

.java-src.lst: $(shell find src -name '*.java')
	find src -name '*.java' >"$@"

target/classes.built: .java-src.lst
	rm -rf target/classes
	mkdir -p target/classes
	javac @.java-src.lst -d target/classes
	touch "$@"
