# MealFinder

Android-приложение для поиска блюд по открытому API [TheMealDB](https://www.themealdb.com/api.php) и сохранения результатов в локальную базу данных.

Проект выполнен в рамках курсового проекта по дисциплине «Разработка мобильных приложений».

---

## Функциональность

Приложение состоит из двух экранов:

1. Экран поиска блюд
   - Поле ввода названия блюда.
   - Кнопка «Найти и сохранить».
   - Отправка HTTP-запроса к API TheMealDB.
   - Отображение найденных блюд (название, категория, кухня).
   - Все найденные блюда сохраняются в локальную базу данных (Room).

2. Экран «Сохранённые блюда»
   - Чтение данных из локальной БД.
   - Отображение списка всех ранее найденных блюд.
   - Список автоматически обновляется при появлении новых записей.

Таким образом выполняются требования курсового проекта:
- ввод данных пользователем;
- отправка HTTP-запроса на выбранное API;
- сохранение результата в БД;
- отображение сохранённых объектов на отдельном экране.

---

## Используемые технологии

- Язык: Kotlin
- UI: Jetpack Compose, Material 3
- Навигация: Navigation Compose
- Работа с сетью: Retrofit + OkHttp + Gson
- Локальное хранилище: Room (SQLite)
- Dependency Injection: Hilt (Dagger)
- Корутины: Kotlin Coroutines, Flow
- Архитектура: разделение на слои
  - data.remote — DTO и Retrofit API
  - data.local — сущности Room, DAO, база данных
  - data.repository — репозиторий, объединяющий сеть и БД
  - presentation — ViewModel’ы и Compose-экраны
  - di — модуль Hilt с зависимостями

---

## Структура проекта

Основные пакеты:

- com.example.mealfinder.data
  - remote.dto — модели ответов MealDto, MealsResponseDto, интерфейс MealApi
  - local — MealEntity, MealDao, MealsDatabase
  - repository — MealRepository, MealRepositoryImpl
- com.example.mealfinder.di
  - AppModule — предоставление Retrofit, MealApi, MealsDatabase, MealDao, MealRepository
  - MealFinderApp — класс Application с @HiltAndroidApp
- com.example.mealfinder.presentation
  - search — экран поиска: SearchViewModel, SearchUiState, SearchScreen
  - saved — экран сохранённых блюд: SavedMealsViewModel, SavedMealsUiState, SavedMealsScreen
  - navigation — MealsNavGraph, sealed-класс Screen
- ui.theme — тема приложения
- MainActivity — стартовая Activity с @AndroidEntryPoint

---

## Как запустить

### Требования

- Android Studio (Hedgehog / Iguana / Ladybug или новее)
- JDK 17 (можно использовать Embedded JDK из Android Studio)
- Подключённый эмулятор или реальное Android-устройство

### Шаги

1. Клонировать репозиторий:

   ```bash
   git clone https://github.com/<username>/MealFinder.git
   cd MealFinder
2. Открыть проект в Android Studio.

3. Дождаться синхронизации Gradle.

4. Выбрать конфигурацию app и нажать Run (зелёная кнопка ▶️).

5. На устройстве/эмуляторе:

Ввести название блюда (например, chicken).

Нажать «Найти и сохранить» — появится список найденных блюд.

Нажать «Сохранённые блюда» — откроется экран со всеми сохранёнными блюдами из базы данных.

---
Используемое API

Приложение работает с публичным API:

TheMealDB — бесплатная база рецептов

Базовый URL: https://www.themealdb.com/api/json/v1/1/

В проекте используется эндпоинт поиска блюд по названию.
