# Visuals (Fabric, Minecraft 1.16.5)

Клиентский мод: положение и размер рук, цвет неба, ESP только на видимых целях.
Меню: Right Shift. Настройки сохраняются в config/visuals.json.

## Сборка
Нужны JDK 17 и Gradle 7.4+ (или `gradle wrapper` один раз, затем ./gradlew).

    gradle build        # jar будет в build/libs/visuals-1.0.0.jar
    gradle runClient    # запуск для теста

## Установка
1. Fabric Loader для 1.16.5
2. Fabric API 0.42.0+1.16 в папку mods
3. visuals-1.0.0.jar в папку mods

Если при запуске миксин ClientWorldMixin не находит цель, в IDE открой ClientWorld и
подставь имя метода, который принимает (Vec3d, float) и возвращает Vec3d.

## Сборка без установки ПО (через GitHub)
1. Создай репозиторий на github.com и загрузи в него все файлы проекта (Add file -> Upload files),
   включая папку .github.
2. Открой вкладку Actions, дождись зелёной галочки у сборки build.
3. Открой запуск и скачай артефакт visuals-jar. Внутри будет jar (не используй файл с -sources в названии).
