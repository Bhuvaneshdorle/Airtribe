# Java setup

LearnTrack was compiled and run with Homebrew OpenJDK **25.0.5.0.3** on macOS. Install a JDK and make its `bin` directory available on your PATH. Open a terminal and check that both commands show the intended version.

```sh
java -version
javac -version
```

## Hello World check

Save this program as `HelloWorld.java`.

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

Run these commands in the same directory.

```sh
javac HelloWorld.java
java HelloWorld
```

During setup, the compiler produced `HelloWorld.class`. Running the class printed `Hello World` in the terminal. The [project README](../README.md) gives the commands for LearnTrack.
