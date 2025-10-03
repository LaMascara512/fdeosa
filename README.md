[invisible_light_fabric_project.md](https://github.com/user-attachments/files/22682966/invisible_light_fabric_project.md)
He preparado un proyecto completo de Fabric 1.21.8 listo para GitHub y compilación automática.

Estructura del proyecto:

invisible-light-mod/
├─ gradle/
│  └─ wrapper/ (archivos del Gradle Wrapper)
├─ src/main/java/com/invisiblelightmod/
│  ├─ InvisibleLightMod.java
│  ├─ InvisibleLightBlock.java
│  └─ LightPlacerItem.java
├─ src/main/resources/
│  └─ fabric.mod.json
├─ build.gradle
├─ settings.gradle
├─ gradlew
└─ gradlew.bat

Además, incluirá el workflow para GitHub Actions en:
.github/workflows/build.yml

Pasos a seguir:
1. Descarga o copia todo el proyecto en tu PC.
2. Crea un repositorio nuevo en GitHub.
3. Sube todos los archivos y carpetas del proyecto al repositorio.
4. Haz push para que el workflow se ejecute automáticamente.
5. Descarga el archivo .jar desde la sección de artifacts del workflow.
6. Copia el .jar en tu carpeta mods/ de Minecraft 1.21.8 Fabric.

Con esto, tendrás el mod listo para usar sin instalar Java ni compilar localmente.

