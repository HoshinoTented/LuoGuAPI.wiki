import java.io.File

val wikiRoot = "https://github.com/HoshinoTented/LuoGuAPI/wiki"
val wikiSourceRoot = "/home/hoshino/Documents/Projects/IntelliJ/Kotlin/LuoGuAPI/wiki"
val rootDir = File("/home/hoshino/Documents/Projects/IntelliJ/Kotlin/LuoGuAPI/src/main/kotlin")
val sidebar = StringBuilder()

fun genDirectory(file : File) : String {
	return rootDir.toPath().relativize(file.toPath()).toString().replace('/', '.').also { fileName ->
		sidebar.appendln("[$fileName]($wikiRoot/$fileName)  ")

		ArrayList<File>().let { packages ->
			ArrayList<File>().let { classes ->
				file.listFiles().forEach {
					if (it.isDirectory) packages.add(it) else if (it.name.first().isUpperCase()) classes.add(it)
				}

				buildString {
					appendln("## Packages")
					packages.forEach { file ->
						genDirectory(file).let { name ->
							appendln("[$name]($wikiRoot/$name)  ")
						}
					}

					appendln()
					appendln("## Classes")
					classes.forEach { file ->
						genClass(file).let { name ->
							appendln("[$name]($wikiRoot/$name)  ")
						}
					}
				}.let { source ->
					File("$wikiSourceRoot/$fileName.md").writeText(source)
				}
			}
		}
	}
}

fun genClass(file : File) : String {
	return file.nameWithoutExtension
}

fun gen(root : File) {
	genDirectory(root)
}

gen(rootDir.toPath().resolve("org").resolve("hoshino9").resolve("luogu").toFile())
File("$wikiSourceRoot/_Sidebar.md").writeText(sidebar.toString())