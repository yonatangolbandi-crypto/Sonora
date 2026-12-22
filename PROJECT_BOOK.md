# SONORA – רשת חברתית למוזיקה (Letterboxd for Music)
## ספר פרויקט גמר מלא – 5 יחידות לימוד בהנדסת תוכנה
**מקצוע:** תכנון ותכנות מערכות – חלופת טלפונים חכמים (שאלון 883589 / פרויקט גמר 5 יח"ל)  
**שנת לימודים:** תשפ"ו (2026)  
**שם התלמיד:** יונתן כהן  
**בית ספר:** תיכון למדעים ואמנויות  
**מנחה הפרויקט:** מורה מוביל למדעי המחשב והנדסת תוכנה  
**נושא הפרויקט:** רשת חברתית אינטראקטיבית לרישום, סקירה, ניהול יומן אישי, קשרי קהילה והמלצות מוזיקה מבוססות בינה מלאכותית (AI)  

---

## תוכן עניינים מפורט
1. [טבלת תכולות הפרויקט ועמידה במחוון משרד החינוך (סעיפים 1–10)](#1-טבלת-תכולות-הפרויקט-ועמידה-במחוון-משרד-החינוך)
2. [פרק 1: מבוא ואפיון המערכת](#2-פרק-1-מבוא-ואפיון-המערכת)
   - 1.1 הרעיון המרכזי והצורך עליו עונה המערכת
   - 1.2 קהל היעד ומאפייניו
   - 1.3 סקירת שוק, מחקר מקדים ומערכות דומות
   - 1.4 חידושים וייחודיות המערכת
   - 1.5 אתגרים טכנולוגיים ודרכי פתרונם
3. [פרק 2: הגדרת דרישות המערכת (Requirements Specification)](#3-פרק-2-הגדרת-דרישות-המערכת)
   - 2.1 דרישות פונקציונליות (Functional Requirements)
   - 2.2 דרישות לא-פונקציונליות (Non-Functional Requirements)
   - 2.3 תרחישי שימוש (Use Cases & Scenarios)
4. [פרק 3: תיאור תחום הידע – פרק מילולי ואובייקטים](#4-פרק-3-תיאור-תחום-הידע--פרק-מילולי-ואובייקטים)
   - 3.1 אובייקטים מרכזיים בתחום הדומיין
   - 3.2 סוגי נתונים ומבני נתונים שנבחרו
   - 3.3 הצדקת הבחירה במבני הנתונים
   - 3.4 פעולות עיקריות המבוצעות על המידע
5. [פרק 4: ארכיטקטורת המערכת ותבניות עיצוב (Design Patterns)](#5-פרק-4-ארכיטקטורת-המערכת-ותבניות-עיצוב)
   - 4.1 חלוקה רב-שכבתית (Multi-Tier Architecture)
   - 4.2 תבניות עיצוב שיושמו בפרויקט (Design Patterns)
   - 4.3 תרשים זרימת מסכים (Screen Navigation Flowchart)
6. [פרק 5: מודל הנתונים ותרשים ERD](#6-פרק-5-מודל-הנתונים-ותרשים-erd)
   - 5.1 מבנה מסד הנתונים היחסי (SQLite)
   - 5.2 פירוט סכמות 9 הטבלאות, מפתחות ראשיים ומפתחות זרים
   - 5.3 תרשים קשרי ישויות (ERD Diagram ב-Mermaid)
   - 5.4 שאילתות מורכבות לדוגמה (JOIN, GROUP BY, טרנזקציות)
7. [פרק 6: תרשים מחלקות מלא ב-UML (Class Diagram)](#7-פרק-6-תרשים-מחלקות-מלא-ב-uml)
   - 6.1 תרשים מחלקות כולל (Mermaid Class Diagram)
   - 6.2 פירוט עקרונות תכנות מונחה עצמים (OOP)
   - 6.3 היררכיית מודלים, ירושה, מימוש ממשקים ופולימורפיזם
   - 6.4 שכבת ה-Data, שכבת התקשורת והמתאמים (Adapters)
8. [פרק 7: אלגוריתמים ורכיבי ליבה טכנולוגיים](#8-פרק-7-אלגוריתמים-ורכיבי-ליבה-טכנולוגיים)
   - 7.1 מנוע בינה מלאכותית והמלצות מוזיקליות (`SonoraAIEngine`)
   - 7.2 ניהול מטמון תמונות זיכרון מבוסס LRU Cache (`ImageLoader`)
   - 7.3 תקשורת רשת ואינטגרציית REST API (`ItunesApiClient`)
   - 7.4 שירות רקע והתראות מערכת (`SonoraSyncService` & Notifications)
   - 7.5 מנגנון השמעת Preview של 30 שניות (`AudioPreviewPlayer`)
   - 7.6 מנגנון קרוסלת "Popular with Friends"
9. [פרק 8: מדריך למשתמש ותיאור מסכי המערכת](#9-פרק-8-מדריך-למשתמש-ותיאור-מסכי-המערכת)
   - 8.1 מסכי ההרשמה, הכניסה והאימות
   - 8.2 מסך הבית והפיד החברתי
   - 8.3 מסך הגילוי והחיפוש (Discover & Search)
   - 8.4 מסך פרטי יצירה מוזיקלית (Music Detail & Review Dialog)
   - 8.5 מסך יומן ההאזנות (Music Diary)
   - 8.6 מסך המלצות הבינה המלאכותית (AI Recommendations)
   - 8.7 מסך הפרופיל האישי ורשימות מותאמות אישית
10. [פרק 9: בדיקות תוכנה ואימות (Software Testing & QA)](#10-פרק-9-בדיקות-תוכנה-ואימות)
11. [פרק 10: סיכום אישי, רפלקציה ומבט לעתיד](#11-פרק-10-סיכום-אישי-רפלקציה-ומבט-לעתיד)
12. [פרק 11: ביבליוגרפיה ומקורות מידע (APA)](#12-פרק-11-ביבליוגרפיה-ומקורות-מידע)

---

## 1. טבלת תכולות הפרויקט ועמידה במחוון משרד החינוך

להלן מיפוי מקיף של רכיבי הפרויקט אל מול דרישות המחוון של משרד החינוך (סעיפים 1–10) ברמת 5 יחידות לימוד:

| סעיף במחוון | דרישת משרד החינוך | כיצד מומש באפליקציית SONORA | מחלקות וקבצים מרכזיים |
| :--- | :--- | :--- | :--- |
| **1–5 (חובה)** | אפליקציית אנדרואיד יציבה ללא קריסות, לוגיקה עסקית מורכבת, ממשק אינטראקטיבי עשיר, אירועים ומאזינים | האפליקציה כתובה ב-Java מלא, נבדקה ומקומפלת בהצלחה בסביבת Gradle 8.13. ממשק משתמש נקי ומודרני (Light Theme עם תמיכה מלאה ב-Material 3), טיפול במצבי קצה ואימות קלטים. | כלל ה-Activities וה-Fragments בפרויקט |
| **6.2** | הורדת נתוני מידע מ-API של שרת באינטרנט ושימוש בהם | מחלקת `ItunesApiClient` מתחברת א-סינכרונית ל-iTunes REST API, שולפת בזמן אמת שירים, אלבומים ואמנים מכל העולם, מפענחת JSON וממירה לאובייקטי דומיין הנשמרים ישירות במסד. | `ItunesApiClient.java`, `DiscoverFragment.java` |
| **6.3** | כתיבת מחלקת Service משמעותית עם הקשר לאפליקציה | מחלקת `SonoraSyncService` (Android Background Service) מבצעת ברקע סינכרון תקופתי של התראות, מעקבים ולייקים, ומחשבת המלצות AI שבועיות. | `SonoraSyncService.java` |
| **6.4 + 7** | מסד נתונים יחסי (SQLite) עם שאילתות מורכבות (JOIN, GROUP BY) | 9 טבלאות יחסיות מלאות המנוהלות ע"י `SonoraDatabaseHelper` ו-`SonoraRepository`. שאילתות `GROUP BY` לחישוב היסטוגרמת דירוגים ו-`JOIN` מרובע לשליפת פיד וביקורות חברים. | `SonoraDatabaseHelper.java`, `SonoraRepository.java` |
| **6.6** | שימוש ב-Thread / Handler / Executor לביצוע רקע | כל פעולות הרשת ומסד הנתונים מבוצעות ב-Thread Pool ייעודי (`ExecutorService` עם 4 Threads), והתוצאות מוחזרות בצורה בטוחה ל-UI Thread באמצעות `Handler(Looper.getMainLooper())`. | `SonoraRepository.java`, `ImageLoader.java`, `SonoraAIEngine.java` |
| **6.9** | שימוש מתקדם ב-RecyclerView | מימוש מתאמים מגוונים עם ViewHolder מותאם: קרוסלה אופקית ("Popular with Friends"), רשת אלבומים, רשימת ביקורות עם אינטראקציית לייק מיידית, יומן האזנות, ורשימות שירים. | `PopularWithFriendsAdapter.java`, `FeedAdapter.java`, `DiaryAdapter.java`, `MusicItemAdapter.java` |
| **6.10** | שימוש ב-Fragments | ארכיטקטורת Single Activity מודרנית עם 5 פרגמנטים דינמיים המנוהלים על ידי `BottomNavigationView` ב-`MainActivity`. | `FeedFragment.java`, `DiscoverFragment.java`, `AIRecommendationsFragment.java`, `DiaryFragment.java`, `ProfileFragment.java` |
| **6.12** | בינה מלאכותית – מנוע אלגוריתמי מורכב | מנוע `SonoraAIEngine` מנתח את היסטוריית הדירוגים, ז'אנרים מובילים, אמנים מועדפים ומצב רוח (Mood Prompt), ומייצר ציון התאמה באחוזים ונימוק מילולי מותאם אישית. | `SonoraAIEngine.java`, `Recommendation.java` |
| **6.13 + 9.2** | AlarmManager + Notifications | הגדרת ערוץ התראות (`NotificationChannel`) והקפצת הודעות מערכת עשירות בעת קבלת המלצות מוזיקה שבועיות, לייקים ותגובות. | `SonoraSyncService.java`, `NotificationsActivity.java` |
| **6.14 + 10.3** | ActivityResultContract לבחירת מדיה | שימוש ב-`ActivityResultLauncher` עם `ActivityResultContracts.GetContent()` לבחירת תמונת פרופיל מהגלריה המקומית ועדכון ה-Avatar בזמן אמת. | `ProfileFragment.java` |
| **10.1** | BroadcastReceiver | מקלט שידור `SonoraBroadcastReceiver` המאזין לשינויי קישוריות רשת ומפעיל סנכרון נתונים אוטומטי כאשר המכשיר חוזר לרשת. | `SonoraBroadcastReceiver.java` |
| **10.2** | SharedPreferences | מחלקת `SessionManager` מנהלת את פרטי המשתמש המחובר, הגדרות התראות ומצב התחברות אוטומטי (Auto-Login). | `SessionManager.java` |
| **11 + OOP** | תכנות מונחה עצמים: ירושה, הפשטה, כימוס וממשקים | היררכיית ירושה שלמה: מחלקה מופשטת `MusicItem` ומחלקות יורשות `Song`, `Album`, `Artist`. מימוש ממשקים `MusicItemInterface`, `SocialInteractable` ו-Callbacks אסינכרוניים. | `MusicItem.java`, `Song.java`, `Album.java`, `Artist.java`, `Review.java`, `User.java` |
| **13** | תפריטים ותיבות דו-שיח אינטראקטיביות (Dialogs) | דיאלוג דירוג וכתיבת ביקורת (כוכבים אינטראקטיביים מ-0.5 עד 5.0), דיאלוג יצירת רשימה, דיאלוג עריכת פרופיל ודיאלוג תגובות. | `MusicDetailActivity.java`, `ProfileFragment.java` |

---

## 2. פרק 1: מבוא ואפיון המערכת

### 1.1 הרעיון המרכזי והצורך עליו עונה המערכת
בעידן שירותי הסטרימינג המודרניים (Spotify, Apple Music, YouTube Music), המוזיקה הפכה למוצר זמין בלחיצת כפתור. עם זאת, קיים פרדוקס מובהק: חוויית ההאזנה הפכה לבודדת ופסיבית. המאזין מקבל פלייליסטים אוטומטיים שנוצרו על ידי אלגוריתמים מסחריים, אך חסר לו הממד האנושי, הקהילתי והתיעודי.

בעולם הקולנוע קיימת זה מכבר פלטפורמה מובילה בשם **Letterboxd**, שבה שוחרי קולנוע מדרגים סרטים, מתעדים את היסטוריית הצפייה שלהם ביומן (Diary), כותבים ביקורות עמוקות ומשתפים רשימות נושאיות.  
פרויקט **SONORA** נולד כדי לגשר על הפער הזה בעולם המוזיקה, ולהוות **"Letterboxd for Music"**:
- פלטפורמה שבה שירים ואלבומים הם יצירות אומנות הראויות לביקורת, דירוג וכתיבה.
- מקום שבו המשתמש יכול לתעד כל האזנה ביומן אישי, לרבות תאריך וסימון האזנה חוזרת (Re-listen).
- רשת חברתית המאפשרת לעקוב אחר חברים ומבקרים בעלי טעם מוזיקלי דומה, ולראות בזמן אמת מהם האלבומים הפופולריים בקרב החברים.
- שילוב בינה מלאכותית המנתחת את טעמו הייחודי של המשתמש ומציעה המלצות מנומקות.

### 1.2 קהל היעד ומאפייניו
קהל היעד של SONORA מגוון:
1. **חובבי מוזיקה מושבעים (Audiophiles / Music Geeks):** מאזינים הנוהגים להאזין לאלבומים מלאים, לחקור דיסקוגרפיות ולנתח יצירות.
2. **מאזינים יומיומיים:** משתמשים המעוניינים לזכור מה שמעו, לשמור רשימות אישיות ולגלות יצירות חדשות.
3. **יוצרי תוכן ומבקרים:** משתמשים המעוניינים לפרסם ביקורות מנומקות, לצבור עוקבים ולפתח דיונים מוזיקליים.

### 1.3 סקירת שוק, מחקר מקדים ומערכות דומות
בשלב המחקר המקדים נבחנו המערכות הקיימות הבאות:
- **Spotify / Apple Music:** יתרונן העצום הוא קטלוג ענק והזרמת שמע, אך חסרונן הבולט הוא היעדר מערכת ביקורות, חוסר יכולת לדרג בכוכבים (1–5), והיעדר יומן האזנות אישי כרונולוגי.
- **RateYourMusic (RYM):** פלטפורמת אינטרנט עשירה ביותר במידע וביקורות, אך ממשק המשתמש (UI/UX) שלה מיושן ביותר, אינו מותאם למובייל ואינו מציע אפליקציית אנדרואיד מודרנית ואינטואיטיבית.
- **Letterboxd:** היוותה את מודל ההשראה המרכזי בעיצוב, במבנה הפיד, ביומן ההאזנות ובחלון 4 האלבומים האהובים ("Favorite Four").

### 1.4 חידושים וייחודיות המערכת
1. **קרוסלת "Popular with Friends":** שילוב ייחודי של עטיפות אלבומים עם אווטאר החבר שהאזין לאלבום ותג דירוג אישי (למשל ★ 4.5), המאפשר חיבור מיידי לטעם החברים.
2. **מנוע המלצות AI משולב מצבי רוח (Mood Prompt):** חיפוש סמנטי המאפשר להקליד מצב רוח (כגון "לילה חורפי שקט" או "אימון אנרגטי") ולקבל המלצות מותאמות אישית עם ציון התאמה באחוזים והסבר מנומק.
3. **היסטוגרמת דירוגי קהילה (Rating Histogram):** תצוגה גרפית מרהיבה של פילוח הדירוגים של כל אלבום (כמה דרגו 5 כוכבים, כמה 4 וכו') בדומה ל-Letterboxd.
4. **תצוגה מקדימה קולית מובנית (Audio Preview):** השמעת 30 שניות מכל שיר ישירות באפליקציה מבלי לצאת לשירות חיצוני.

### 1.5 אתגרים טכנולוגיים ודרכי פתרונם
- **אתגר 1: עומס זיכרון וביצועי תצוגה בגלילה עקב ריבוי תמונות עטיפה.**  
  *פתרון:* פיתוח מחלקת `ImageLoader` המממשת זיכרון מטמון מבוסס אלגוריתם `LruCache` (הקצאת שמינית מזיכרון ה-RAM הזמין), הורדת תמונות ברקע ע"י `ExecutorService` בעל 4 Threads, והצגת התמונה עם אנימציית Fade-in חלקה למניעת קפיצות.
- **אתגר 2: גישה אחידה למסד הנתונים ממספר מסכים במקביל.**  
  *פתרון:* מימוש תבנית `Repository` כ-Singleton thread-safe, המרכזת את כל הפעולות מול ה-SQLite ומספקת Callbacks אסינכרוניים ל-UI Thread.
- **אתגר 3: אינטגרציה רציפה בין מסד נתונים מקומי לשרת חיצוני.**  
  *פתרון:* שילוב לקוח REST API מול Apple iTunes המאפשר חיפוש כל שיר/אלבום בעולם, שמירתו אוטומטית במסד המקומי בעת הוספת ביקורת, ויצירת חוויית Offline חלקה.

---

## 3. פרק 2: הגדרת דרישות המערכת

### 3.1 דרישות פונקציונליות (Functional Requirements)
1. **ניהול משתמשים ואימות:**
   - רישום משתמש חדש (שם משתמש, אימייל, סיסמה מוצפנת, שם תצוגה).
   - התחברות למערכת ובדיקת תקינות פרטים מול טבלת `users`.
   - אפשרות כניסה מהירה (Demo Login) לצורכי בחינה והדגמה.
   - ניהול התחברות קבועה באמצעות `SessionManager` מבוסס `SharedPreferences`.
2. **פרופיל אישי ומעקב חברתי:**
   - צפייה בפרופיל משתמש: ביוגרפיה, מונה עוקבים, מונה נעקבים, כמות ביקורות וכמות רשומות יומן.
   - בחירת 4 האלבומים האהובים ביותר ("Favorite Four") המוצגים בראש הפרופיל.
   - שינוי תמונת פרופיל ישירות מגלריית התמונות של המכשיר באמצעות `ActivityResultLauncher`.
   - מעקב אחר משתמשים אחרים (Follow / Unfollow).
3. **קטלוג וחיפוש מוזיקה:**
   - צפייה בקטלוג מקומי עשיר הממויין לפי פופולריות ודירוג.
   - חיפוש טקסטואלי רב-שכבתי (שירים, אלבומים ואמנים).
   - סינון תוצאות לפי קטגוריות באמצעות `ChipGroup` (הכל, אלבומים, שירים, אמנים).
   - חיפוש חי מקוון במיליוני שירים דרך ה-iTunes REST API.
4. **עמוד פריט מוזיקלי (Music Detail):**
   - הצגת עטיפה איכותית, אמן, שנת הוצאה, ז'אנר וממוצע דירוגים קהילתי.
   - הצגת היסטוגרמת דירוגים גרפית (פילוח 1–5 כוכבים).
   - השמעת דגימת שמע של 30 שניות באמצעות `AudioPreviewPlayer` (מבוסס `MediaPlayer`).
   - רשימת שירים (Tracklist) עבור אלבומים ודיסקוגרפיה עבור אמנים.
5. **ביקורות ודירוגים (Reviews & Ratings):**
   - פתיחת דיאלוג כתיבת ביקורת עם דירוג כוכבים אינטראקטיבי (0.5 עד 5.0 כוכבים).
   - שמירת טקסט הביקורת, תאריך הפרסום, ועדכון אוטומטי של ממוצע הדירוגים הכללי של הפריט.
   - הזנת ביקורת גורמת אוטומטית לרישום תואם ביומן ההאזנות האישי.
   - סימון לייקים (Like) לביקורות עם אנימציית לב ועדכון מונה הלייקים.
   - הוספת תגובות (Comments) לביקורות.
6. **פיד חברתי (Feed):**
   - הצגת קרוסלת **"Popular with Friends"** המציגה את האלבומים המובילים בקרב החברים שאחריהם המשתמש עוקב, בצירוף תמונת הפרופיל של החבר והדירוג שהעניק.
   - הצגת פיד ביקורות כרונולוגי של הקהילה והחברים.
7. **יומן האזנות (Music Diary):**
   - רישום כרונולוגי של כל יצירה שהמשתמש האזין לה, כולל תאריך האזנה.
   - אפשרות סימון "האזנה חוזרת" (Re-listen) המציגה תג ייעודי.
   - חלוקה נוחה לפי חודשים ושנים באמצעות `FormatUtils`.
8. **רשימות מוזיקה (Music Lists):**
   - יצירת רשימות אישיות (שם, תיאור, פריטים מוזיקליים).
   - הגדרת פרטיות (רשימה ציבורית או פרטית).
   - צפייה בפירוט רשימה ב-`ListDetailActivity`.
9. **מנוע המלצות AI (AI Recommendations):**
   - ניתוח העדפות המשתמש (ז'אנרים אהובים ודירוגים מעל 4 כוכבים).
   - הפקת רשימת המלצות מותאמות אישית עם אחוזי התאמה ונימוק מילולי.
   - חיפוש המלצות לפי מצב רוח / פרומפט חופשי (Mood Generator).
10. **שירות רקע והתראות (Background Services & Notifications):**
    - שירות `SonoraSyncService` הרץ ברקע ומסנכרן התראות חדשות.
    - שיגור התראות מערכת (System Notifications) בערוץ ייעודי על עדכונים חדשים.
    - מסך התראות ייעודי (`NotificationsActivity`) המציג היסטוריית התראות.

### 3.2 דרישות לא-פונקציונליות (Non-Functional Requirements)
1. **ביצועים (Performance):**
   - טעינת ממשק חלקה (60 FPS) ללא חסימת ה-Main Thread בזכות שימוש ב-`ExecutorService`.
   - צמצום תעבורת רשת וטעינה מיידית של תמונות עטיפה באמצעות `LruCache`.
2. **אמינות ועמידות (Reliability):**
   - תמיכה מלאה בעבודה Offline מול מסד הנתונים המקומי SQLite.
   - טיפול בחריגות תקשורת (Network Timeouts, שגיאות HTTP) ללא קריסת האפליקציה.
3. **אבטחה (Security):**
   - מניעת הזרקות קוד (SQL Injection) ע"י שימוש ב-Prepared Statements וב-`rawQuery` עם פרמטרי החלפה (`?`).
   - הצפנת סיסמאות ושמירת נתוני מפתח מוצנעים ב-`SharedPreferences`.
4. **שמישות וחוויית משתמש (Usability & UX):**
   - ממשק מעוצב ונקי (Light Theme עם תמיכה מלאה בהנחיות Material Design 3).
   - כרטיסיות אלבומים ופיל דירוג מעוצבים התואמים במדויק את המבנה המקצועי של Letterboxd.

---

## 4. פרק 3: תיאור תחום הידע – פרק מילולי ואובייקטים

### 4.1 אובייקטים מרכזיים בתחום הדומיין
1. **משתמש (`User`):** מייצג משתמש במערכת. כולל מזהה ייחודי, שם משתמש, כתובת דוא"ל, סיסמה מוצפנת, שם תצוגה, ביוגרפיה, קישור לתמונת פרופיל (או משאב מקומי), רשימת 4 האלבומים האהובים (JSON), ומוני עוקבים/נעקבים.
2. **פריט מוזיקלי מופשט (`MusicItem`):** מחלקת-על מופשטת המרכזת את התכונות המשותפות לכל ישות מוזיקלית: מזהה ייחודי, כותרת, שם אמן, קישור לעטיפה, שנת הוצאה, ז'אנר מוזיקלי, ממוצע דירוגים, כמות דירוגים וסוג הפריט (Song / Album / Artist).
3. **שיר (`Song`):** יורש מ-`MusicItem`. מרחיב את הישות המוזיקלית בתכונות ייחודיות לשיר: מספר רצועה באלבום, משך השיר בשניות, שם האלבום המכיל, וכתובת URL לתצוגה מקדימה קולית של 30 שניות.
4. **אלבום (`Album`):** יורש מ-`MusicItem`. מרחיב את הישות המוזיקלית בתכונות של אלבום שלם: כמות רצועות כוללת, חברת תקליטים (Record Label), ורשימת אובייקטי `Song` הכלולים בו.
5. **אמן (`Artist`):** יורש מ-`MusicItem`. מרחיב את הישות המוזיקלית בתכונות של יוצר: ביוגרפיה מלאה, מדינת מוצא, שנת תחילת פעילות ודיסקוגרפיה.
6. **ביקורת (`Review`):** מייצגת ביקורת שנכתבה על פריט מוזיקלי. כוללת מזהה ביקורת, מזהה משתמש כותב, מזהה הפריט המוזיקלי, דירוג מספרי (0.5–5.0), טקסט ביקורת חופשי, חותמת זמן, מונה לייקים, מונה תגובות, וחיווי האם המשתמש הנוכחי סימן לייק. מממשת את הממשק `SocialInteractable`.
7. **פריט פופולרי בקרב חברים (`PopularFriendItem`):** מודל מיוחד המשלב פריט מוזיקלי (בדרך כלל אלבום) יחד עם פרטי החבר שהאזין לו (מזהה, שם, תמונת אווטאר), הדירוג שהעניק, וטקסט הביקורת הקצר שלו, לצורך הצגה ישירה בקרוסלת הפיד.
8. **רשומת יומן (`DiaryEntry`):** מייצגת תיעוד אישי של האזנה. כוללת מזהה רשומה, מזהה משתמש, מזהה פריט מוזיקלי, חותמת זמן של מועד ההאזנה, חיווי האזנה חוזרת (Re-listen flag), הערות אישיות ודירוג.
9. **רשימת מוזיקה (`MusicList`):** מייצגת רשימת השמעה/אוסף נושאי שיצר משתמש (למשל: "אלבומי רוק משנות ה-70"). כוללת כותרת, תיאור, מזהה יוצר, רשימת מזהי פריטים מוזיקליים, והגדרת פרטיות (ציבורי/פרטי).
10. **תגובה (`Comment`):** מייצגת תגובה טקסטואלית שנכתבה על גבי ביקורת קיימת.
11. **המלצת AI (`Recommendation`):** מייצגת המלצה שנוצרה על ידי מנוע הבינה המלאכותית, כולל הפריט המומלץ, אחוז ההתאמה (Match Percentage) והנימוק המילולי שהופק ע"י האלגוריתם.
12. **התראת מערכת (`NotificationItem`):** מייצגת אירוע מערכתי (לייק חדש, תגובה, מעקב חדש, המלצה שבועית).

### 4.2 סוגי נתונים ומבני נתונים שנבחרו
- **`SQLiteDatabase`:** מסד נתונים יחסי מקומי מלא לניהול קשרים מורכבים (1:N ו-N:M), חישובי ממוצעים ושאילתות מורכבות.
- **`List<T>` ו-`ArrayList<T>`:** רשימות דינמיות גנריות המאפשרות הוספה ושליפה מהירה בזמן ריצה והזנת נתונים ישירה למתאמי ה-RecyclerView.
- **`Map<K, V>` ו-`HashMap<K, V>`:** מיפויים אסוציאטיביים יעילים עבור:
  - שמירת התפלגות הדירוגים של אלבום (`Map<Integer, Integer>`) לצורך בניית ההיסטוגרמה.
  - שקלול וקטור ההעדפות של המשתמש לפי ז'אנרים (`Map<String, Double>`) במנוע הבינה המלאכותית.
- **`LruCache<String, Bitmap>`:** מבנה נתונים אלגוריתמי מתקדם המבוסס על `LinkedHashMap` עם מדיניות פינוי של Least Recently Used, המאפשר שמירת תמונות מפוענחות בזיכרון ה-RAM ומניעת חריגת זיכרון (`OutOfMemoryError`).
- **`Set<String>` ו-`HashSet<String>`:** מניעת כפילויות של מזהי פריטים בזמן סינון תוצאות והצלבת נתונים.

### 4.3 הצדקת הבחירה במבני הנתונים
הבחירה במסד נתונים יחסי (SQLite) נובעת מהצורך בעקביות נתונים (ACID) וקשרים חברתיים הדוקים (משתמש כותב ביקורות, ביקורות מקבלות לייקים ותגובות, משתמשים עוקבים אחרי משתמשים).  
שימוש ב-`LruCache` מוצדק עקב המשקל הרב של תמונות עטיפה באפליקציות מוזיקה; ללא מטמון כזה, המכשיר היה קורס לאחר גלילה של מספר עשרות אלבומים עקב ניצול יתר של זיכרון ה-Heap.

---

## 5. פרק 4: ארכיטקטורת המערכת ותבניות עיצוב

### 5.1 חלוקה רב-שכבתית (Multi-Tier Architecture)
הפרויקט בנוי בארכיטקטורה מודולרית של הפרדת רשויות:
1. **שכבת התצוגה (Presentation Layer):**
   - **Activities:** מנהלות את מחזור חיי המסכים הראשיים (`MainActivity`, `AuthActivity`, `MusicDetailActivity`, `UserProfileActivity`, `ListDetailActivity`, `NotificationsActivity`, `SplashActivity`).
   - **Fragments:** מודולים דינמיים בעלי מחזור חיים עצמאי המוטמעים ב-`MainActivity` (`FeedFragment`, `DiscoverFragment`, `AIRecommendationsFragment`, `DiaryFragment`, `ProfileFragment`).
   - **Adapters & ViewHolders:** מתאמים המקשרים בין מבני הנתונים לרכיבי התצוגה של ה-`RecyclerView`.
2. **שכבת הלוגיקה העסקית (Domain / Business Logic Layer):**
   - `SonoraAIEngine`: אלגוריתמי ניתוח והמלצות.
   - `AudioPreviewPlayer`: ניהול השמעת דגימות אודיו.
   - `SessionManager`: ניהול מצב החיבור של המשתמש.
   - `FormatUtils`: עיצוב תאריכים יחסיים וכוכבים.
3. **שכבת הנתונים (Data Layer):**
   - `SonoraRepository`: מאגר הנתונים המרכזי המהווה שער גישה יחיד (Single Source of Truth).
   - `SonoraDatabaseHelper`: מנהל ה-SQLite (סכמות, שדרוגים ושליפות).
   - `ItunesApiClient`: תקשורת מול שרת ה-API של Apple.

### 5.2 תבניות עיצוב שיושמו בפרויקט (Design Patterns)
1. **Repository Pattern:** מנתק לחלוטין את שכבת ה-UI מאופן אחסון המידע. ה-Fragments אינם יודעים האם המידע מגיע מטבלת SQLite מקומית או מ-iTunes Web API.
2. **Singleton Pattern:** מחלקות מרכזיות המנהלות משאבי מערכת יחידים ממומשות כ-Singleton בטוח לריבוי נימים (`SonoraRepository`, `ItunesApiClient`, `ImageLoader`, `AudioPreviewPlayer`, `SonoraAIEngine`, `SessionManager`).
3. **Observer / Callback Pattern:** שימוש בממשקי מאזינים (לדוגמה: `RepositoryCallback<T>`, `ApiCallback<T>`, `PlaybackListener`) המאפשרים פעולות א-סינכרוניות מבלי לחסום את שרשור הממשק.
4. **Adapter Pattern:** שימוש נרחב במתאמי Android RecyclerView להתאמת מודלים שונים לכרטיסיות תצוגה מגוונות.

### 5.3 תרשים זרימת מסכים (Screen Navigation Flowchart)

```mermaid
flowchart TD
    Splash["מסך פתיחה (SplashActivity)"] -->|בדיקת Session שמור| CheckAuth{מחובר?}
    CheckAuth -->|לא| Auth["מסך כניסה והרשמה (AuthActivity)"]
    CheckAuth -->|כן| Main["מסך ראשי (MainActivity)"]
    Auth -->|כניסה מוצלחת / משתמש הדגמה| Main

    subgraph "סרגל ניווט תחתון (BottomNavigationView)"
        Main --> Tab1["פיד חברתי (FeedFragment)"]
        Main --> Tab2["גילוי וחיפוש (DiscoverFragment)"]
        Main --> Tab3["המלצות AI (AIRecommendationsFragment)"]
        Main --> Tab4["יומן האזנות (DiaryFragment)"]
        Main --> Tab5["פרופיל אישי (ProfileFragment)"]
    end

    Tab1 -->|לחיצה על אלבום בקרוסלה| Detail["פרטי יצירה (MusicDetailActivity)"]
    Tab1 -->|לחיצה על ביקורת בפיד| Detail
    Tab1 -->|לחיצה על אווטאר חבר| OtherUser["פרופיל חבר (UserProfileActivity)"]

    Tab2 -->|לחיצה על תוצאת חיפוש מקומית/רשת| Detail
    Tab2 -->|חיפוש ברשת| iTunes["Apple iTunes REST API"]

    Tab3 -->|לחיצה על המלצה מנומקת| Detail
    Tab3 -->|הפעלת מחולל מצב רוח| AIEngine["מנוע בינה מלאכותית SonoraAIEngine"]

    Tab4 -->|לחיצה על שורת יומן| Detail

    Tab5 -->|לחיצה על אחד מ-4 האהובים| Detail
    Tab5 -->|לחיצה על רשימה מותאמת| ListAct["פרטי רשימה (ListDetailActivity)"]
    Tab5 -->|עריכת תמונת פרופיל| Gallery["גלריית המכשיר (ActivityResultLauncher)"]

    Main -->|לחיצה על פעמון עליון| NotifAct["התראות מערכת (NotificationsActivity)"]

    Detail -->|דיאלוג| ReviewDlg["דיאלוג כתיבת ביקורת ודירוג כוכבים"]
    Detail -->|השמעה| AudioPlayer["נגן Preview של 30 שניות (AudioPreviewPlayer)"]
```

---

## 6. פרק 5: מודל הנתונים ותרשים ERD

### 6.1 מבנה מסד הנתונים היחסי (SQLite)
מסד הנתונים נקרא `sonora_app.db` ומנוהל ע"י `SonoraDatabaseHelper`. המסד מכיל **9 טבלאות יחסיות** עם מפתחות ראשיים, מפתחות זרים, ואינדקסים לשליפה מהירה.

### 6.2 פירוט סכמות 9 הטבלאות
1. **`users` (משתמשים):**
   - `id` (INTEGER PRIMARY KEY AUTOINCREMENT)
   - `username` (TEXT UNIQUE NOT NULL)
   - `email` (TEXT UNIQUE NOT NULL)
   - `password_hash` (TEXT NOT NULL)
   - `display_name` (TEXT)
   - `bio` (TEXT)
   - `avatar_url` (TEXT)
   - `favorite_music_ids` (TEXT - מערך JSON של מזהי 4 האלבומים האהובים)
   - `created_at` (INTEGER)
2. **`music_items` (קטלוג מוזיקה ראשי):**
   - `id` (INTEGER PRIMARY KEY AUTOINCREMENT)
   - `external_id` (TEXT UNIQUE)
   - `title` (TEXT NOT NULL)
   - `artist` (TEXT NOT NULL)
   - `cover_url` (TEXT)
   - `release_year` (INTEGER)
   - `genre` (TEXT)
   - `item_type` (TEXT - "album", "song", "artist")
   - `average_rating` (REAL DEFAULT 0.0)
   - `ratings_count` (INTEGER DEFAULT 0)
   - `preview_url` (TEXT)
   - `extra_info_1` (TEXT - לשימוש שירים: משך זמן; לאמנים: ביוגרפיה)
   - `extra_info_2` (TEXT - לשימוש אלבומים: כמות רצועות; לאמנים: מדינה)
3. **`reviews` (ביקורות ודירוגים):**
   - `id` (INTEGER PRIMARY KEY AUTOINCREMENT)
   - `user_id` (INTEGER FK -> users.id)
   - `music_item_id` (INTEGER FK -> music_items.id)
   - `rating` (REAL NOT NULL - 0.5 עד 5.0)
   - `review_text` (TEXT)
   - `likes_count` (INTEGER DEFAULT 0)
   - `comments_count` (INTEGER DEFAULT 0)
   - `created_at` (INTEGER)
4. **`diary_entries` (יומן האזנות אישי):**
   - `id` (INTEGER PRIMARY KEY AUTOINCREMENT)
   - `user_id` (INTEGER FK -> users.id)
   - `music_item_id` (INTEGER FK -> music_items.id)
   - `listened_date` (INTEGER NOT NULL)
   - `is_relisten` (INTEGER DEFAULT 0 - 0 או 1)
   - `personal_notes` (TEXT)
   - `rating` (REAL)
   - `created_at` (INTEGER)
5. **`music_lists` (רשימות מוזיקה אישיות וציבוריות):**
   - `id` (INTEGER PRIMARY KEY AUTOINCREMENT)
   - `user_id` (INTEGER FK -> users.id)
   - `title` (TEXT NOT NULL)
   - `description` (TEXT)
   - `item_ids` (TEXT - מערך JSON של מזהי פריטים)
   - `is_private` (INTEGER DEFAULT 0)
   - `created_at` (INTEGER)
6. **`comments` (תגובות לביקורות):**
   - `id` (INTEGER PRIMARY KEY AUTOINCREMENT)
   - `review_id` (INTEGER FK -> reviews.id)
   - `user_id` (INTEGER FK -> users.id)
   - `comment_text` (TEXT NOT NULL)
   - `created_at` (INTEGER)
7. **`review_likes` (לייקים לביקורות – קשר N:M למניעת כפילות):**
   - `user_id` (INTEGER FK -> users.id)
   - `review_id` (INTEGER FK -> reviews.id)
   - PRIMARY KEY (`user_id`, `review_id`)
8. **`social_follows` (מעקב חברתי בין משתמשים – קשר N:M):**
   - `follower_id` (INTEGER FK -> users.id)
   - `following_id` (INTEGER FK -> users.id)
   - PRIMARY KEY (`follower_id`, `following_id`)
9. **`notifications` (התראות מערכת):**
   - `id` (INTEGER PRIMARY KEY AUTOINCREMENT)
   - `user_id` (INTEGER FK -> users.id)
   - `actor_id` (INTEGER FK -> users.id)
   - `type` (TEXT)
   - `reference_id` (INTEGER)
   - `message` (TEXT)
   - `is_read` (INTEGER DEFAULT 0)
   - `created_at` (INTEGER)

### 6.3 תרשים קשרי ישויות (ERD Diagram)

```mermaid
erDiagram
    USERS ||--o{ REVIEWS : "כותב"
    USERS ||--o{ DIARY_ENTRIES : "מתעד ביומן"
    USERS ||--o{ MUSIC_LISTS : "יוצר רשימות"
    USERS ||--o{ COMMENTS : "מפרסם תגובות"
    USERS ||--o{ REVIEW_LIKES : "מסמן לייק"
    USERS ||--o{ SOCIAL_FOLLOWS : "עוקב / נעקב"
    USERS ||--o{ NOTIFICATIONS : "מקבל התראות"

    MUSIC_ITEMS ||--o{ REVIEWS : "מבוקר על ידי"
    MUSIC_ITEMS ||--o{ DIARY_ENTRIES : "נרשם כהאזנה"

    REVIEWS ||--o{ COMMENTS : "מכיל תגובות"
    REVIEWS ||--o{ REVIEW_LIKES : "מקבל לייקים"

    USERS {
        int id PK
        string username UK
        string email UK
        string password_hash
        string display_name
        string bio
        string avatar_url
        string favorite_music_ids
        long created_at
    }

    MUSIC_ITEMS {
        int id PK
        string external_id UK
        string title
        string artist
        string cover_url
        int release_year
        string genre
        string item_type
        float average_rating
        int ratings_count
        string preview_url
    }

    REVIEWS {
        int id PK
        int user_id FK
        int music_item_id FK
        float rating
        string review_text
        int likes_count
        int comments_count
        long created_at
    }

    DIARY_ENTRIES {
        int id PK
        int user_id FK
        int music_item_id FK
        long listened_date
        int is_relisten
        string personal_notes
        float rating
        long created_at
    }

    MUSIC_LISTS {
        int id PK
        int user_id FK
        string title
        string description
        string item_ids
        int is_private
        long created_at
    }

    COMMENTS {
        int id PK
        int review_id FK
        int user_id FK
        string comment_text
        long created_at
    }

    REVIEW_LIKES {
        int user_id PK,FK
        int review_id PK,FK
    }

    SOCIAL_FOLLOWS {
        int follower_id PK,FK
        int following_id PK,FK
    }

    NOTIFICATIONS {
        int id PK
        int user_id FK
        int actor_id FK
        string type
        int reference_id
        string message
        int is_read
        long created_at
    }
```

### 6.4 שאילתות מורכבות לדוגמה
- **שאילתת `GROUP BY` לחישוב התפלגות הדירוגים בהיסטוגרמה:**
```sql
SELECT CAST(ROUND(rating) AS INTEGER) AS star_level, COUNT(*) AS count
FROM reviews
WHERE music_item_id = ?
GROUP BY star_level;
```
- **שאילתת `JOIN` מרובעת לשליפת פיד מותאם אישית הכולל חיווי לייק של המשתמש הנוכחי וסינון לפי חברים:**
```sql
SELECT r.*, m.title, m.artist, m.cover_url, u.username, u.display_name, u.avatar_url,
       (CASE WHEN l.user_id IS NOT NULL THEN 1 ELSE 0 END) AS is_liked_by_me
FROM reviews r
JOIN music_items m ON r.music_item_id = m.id
JOIN users u ON r.user_id = u.id
LEFT JOIN review_likes l ON r.id = l.review_id AND l.user_id = ?
ORDER BY r.created_at DESC LIMIT 30;
```
- **שאילתה לשליפת האלבומים המובילים בקרב החברים (Popular with Friends):**
```sql
SELECT m.*, u.id AS friend_id, u.username AS friend_username, u.avatar_url AS friend_avatar,
       r.rating AS friend_rating, r.id AS review_id, r.review_text
FROM reviews r
JOIN social_follows f ON r.user_id = f.following_id AND f.follower_id = ?
JOIN music_items m ON r.music_item_id = m.id
JOIN users u ON r.user_id = u.id
WHERE r.rating >= 4.0
ORDER BY r.created_at DESC LIMIT 10;
```

---

## 7. פרק 6: תרשים מחלקות מלא ב-UML (Class Diagram)

### 7.1 תרשים מחלקות כולל (Mermaid Class Diagram)

```mermaid
classDiagram
    %% ממשקים ומחלקות מופשטות
    class MusicItemInterface {
        <<interface>>
        +getId() String
        +getTitle() String
        +getArtist() String
        +getCoverUrl() String
        +getItemType() String
        +getAverageRating() double
        +getRatingsCount() int
    }

    class SocialInteractable {
        <<interface>>
        +getId() String
        +getLikesCount() int
        +setLikesCount(int)
        +isLiked() boolean
        +setLiked(boolean)
        +getCommentsCount() int
    }

    class OnItemClickListener {
        <<interface>>
        +onItemClick(MusicItem)
    }

    %% מודלים והיררכיית ירושה
    class MusicItem {
        <<abstract>>
        #String id
        #String title
        #String artist
        #String coverUrl
        #String itemType
        #int releaseYear
        #String genre
        #double averageRating
        #int ratingsCount
        #String previewUrl
        +getFormattedRating() String
        +getDetailedSubtitle()* String
        +compareTo(MusicItem) int
    }

    class Song {
        -int trackNumber
        -int durationSeconds
        -String albumTitle
        +getDurationSeconds() int
        +getFormattedDuration() String
        +getDetailedSubtitle() String
    }

    class Album {
        -int trackCount
        -String recordLabel
        -List~Song~ tracks
        +getTrackCount() int
        +getRecordLabel() String
        +addTrack(Song)
        +getDetailedSubtitle() String
    }

    class Artist {
        -String bio
        -String country
        -List~Album~ discography
        +getBio() String
        +getCountry() String
        +getDetailedSubtitle() String
    }

    MusicItemInterface <|.. MusicItem : מממש
    MusicItem <|-- Song : יורש
    MusicItem <|-- Album : יורש
    MusicItem <|-- Artist : יורש
    Album "1" *-- "*" Song : מכיל רצועות

    class User {
        -String id
        -String username
        -String email
        -String displayName
        -String bio
        -String avatarUrl
        -List~String~ favoriteMusicIds
        -int followersCount
        -int followingCount
        +getId() String
        +getUsername() String
        +getDisplayName() String
    }

    class Review {
        -String id
        -String userId
        -String musicItemId
        -double rating
        -String reviewText
        -int likesCount
        -int commentsCount
        -long createdAt
        -boolean isLiked
        +getRating() double
        +getReviewText() String
    }

    SocialInteractable <|.. Review : מממש

    class PopularFriendItem {
        -MusicItem musicItem
        -String friendUserId
        -String friendUsername
        -String friendAvatarUrl
        -double rating
        -String reviewId
        -String reviewText
        -int coverResId
        -int avatarResId
        +getMusicItem() MusicItem
        +getFriendUsername() String
        +getRating() double
    }

    PopularFriendItem --> MusicItem : מכיל
    PopularFriendItem --> User : מייצג חבר

    class DiaryEntry {
        -String id
        -String userId
        -String musicItemId
        -long listenedTimestamp
        -boolean isReListen
        -String personalNotes
        -double rating
        +isReListen() boolean
        +getListenedTimestamp() long
    }

    class MusicList {
        -String id
        -String userId
        -String title
        -String description
        -List~String~ itemIds
        -boolean isPrivate
        +getTitle() String
        +getItemIds() List
    }

    class Recommendation {
        -MusicItem musicItem
        -int matchPercentage
        -String reasoning
        +getMusicItem() MusicItem
        +getMatchPercentage() int
        +getReasoning() String
    }

    Recommendation --> MusicItem : ממליץ על

    %% שכבת הנתונים
    class SonoraDatabaseHelper {
        -static SonoraDatabaseHelper instance
        -static String DATABASE_NAME
        -static int DATABASE_VERSION
        +onCreate(SQLiteDatabase)
        +onUpgrade(SQLiteDatabase, int, int)
        -seedInitialData(SQLiteDatabase)
    }

    class SonoraRepository {
        -static SonoraRepository instance
        -SonoraDatabaseHelper dbHelper
        -ExecutorService executor
        -Handler mainHandler
        +static getInstance(Context) SonoraRepository
        +authenticateUser(String, String, Callback)
        +registerUser(User, String, Callback)
        +getFeedReviews(String, Callback)
        +getPopularWithFriends(String, Callback)
        +addReview(Review, Callback)
        +getUserDiary(String, Callback)
        +searchMusic(String, Callback)
        +toggleLike(String, String, Callback)
    }

    SonoraRepository --> SonoraDatabaseHelper : משתמש ב-
    SonoraRepository --> MusicItem
    SonoraRepository --> Review
    SonoraRepository --> PopularFriendItem
    SonoraRepository --> DiaryEntry

    %% תקשורת, שירותים ועזרים
    class ItunesApiClient {
        -static ItunesApiClient instance
        -ExecutorService executor
        -Handler mainHandler
        +searchMusic(String, String, ApiCallback)
        -parseJsonResponse(String) List
    }

    class SonoraAIEngine {
        -static SonoraAIEngine instance
        -SonoraRepository repository
        -ExecutorService executor
        +generatePersonalizedRecommendations(String, AIRecommendationCallback)
        +generateMoodRecommendations(String, AIRecommendationCallback)
        -calculateTasteVector(List) Map
    }

    class ImageLoader {
        -static ImageLoader instance
        -LruCache~String, Bitmap~ memoryCache
        -ExecutorService executor
        -Handler mainHandler
        +load(String, ImageView, int)
    }

    class AudioPreviewPlayer {
        -static AudioPreviewPlayer instance
        -MediaPlayer mediaPlayer
        +playOrPause(String, String)
        +stop()
    }

    class SessionManager {
        -static SessionManager instance
        -SharedPreferences prefs
        +saveUserSession(User)
        +getCurrentUser() User
        +isLoggedIn() boolean
        +logout()
    }

    %% ממשק משתמש
    class MainActivity {
        -BottomNavigationView bottomNav
        -SonoraRepository repository
        +onCreate(Bundle)
        -setupNavigation()
    }

    class FeedFragment {
        -RecyclerView rvPopular
        -RecyclerView rvFeed
        -PopularWithFriendsAdapter popularAdapter
        -FeedAdapter feedAdapter
        +onViewCreated(View, Bundle)
        -loadData()
    }

    class PopularWithFriendsAdapter {
        -List~PopularFriendItem~ items
        +onCreateViewHolder()
        +onBindViewHolder()
    }

    class FeedAdapter {
        -List~Review~ reviews
        +onCreateViewHolder()
        +onBindViewHolder()
    }

    class MusicDetailActivity {
        -MusicItem musicItem
        -AudioPreviewPlayer player
        +onCreate(Bundle)
        -showAddReviewDialog()
    }

    MainActivity --> FeedFragment : מכיל
    FeedFragment --> PopularWithFriendsAdapter : מחזיק
    FeedFragment --> FeedAdapter : מחזיק
    FeedFragment --> SonoraRepository : פונה ל-
    PopularWithFriendsAdapter --> PopularFriendItem : מציג
    FeedAdapter --> Review : מציג
    MusicDetailActivity --> AudioPreviewPlayer : משמיע
    MusicDetailActivity --> SonoraRepository : שומר ביקורת
```

### 6.2 פירוט עקרונות תכנות מונחה עצמים (OOP)
1. **הפשטה (Abstraction):** המחלקה `MusicItem` מוגדרת כמחלקה מופשטת (`abstract`) המרכזת תכונות משותפות ומגדירה מתודה מופשטת `getDetailedSubtitle()` שכל מחלקה יורשת מחויבת לממש באופן ייחודי לה.
2. **הורשה (Inheritance):** המחלקות `Song`, `Album` ו-`Artist` יורשות מ-`MusicItem` ומרחיבות אותה בתכונות ספציפיות.
3. **כימוס (Encapsulation):** כל השדות במודלים מוגדרים כ-`private` או `protected` והגישה אליהם מבוצעת דרך מתודות Getters ו-Setters עם בדיקות תקינות.
4. **פולימורפיזם (Polymorphism):** מתאמי ה-`RecyclerView` ומנוע החיפוש עובדים מול טיפוס הבסיס `MusicItem`. בזמן ריצה, כל אובייקט מתנהג לפי המימוש הקונקרטי שלו (לדוגמה קריאה ל-`getDetailedSubtitle()` מחזירה משך זמן עבור שיר וכמות רצועות עבור אלבום).
5. **מימוש ממשקים (Interfaces):** המחלקות מממשות ממשקים ייעודיים כגון `MusicItemInterface`, `SocialInteractable`, `Comparable<MusicItem>`, ו-`Serializable` המאפשר העברת אובייקטים ב-Intent.

---

## 8. פרק 7: אלגוריתמים ורכיבי ליבה טכנולוגיים

### 8.1 מנוע בינה מלאכותית והמלצות מוזיקליות (`SonoraAIEngine`)
המנוע מממש מודל אלגוריתמי היברידי (Content-Based & Collaborative Filtering):
1. **חישוב וקטור העדפות (Preference Vector):**
   המנוע סורק את יומן ההאזנות והביקורות של המשתמש ומבודד יצירות שקיבלו דירוג גבוה ($\ge 4.0$ כוכבים).  
   עבור כל ז'אנר ואמן, מחושב ציון משוקלל:
   $$\text{Weight}(item) = \frac{\text{Rating} - 2.5}{2.5}$$
   כך ביקורת של 5.0 כוכבים מעניקה משקל מרבי ($+1.0$), בעוד ביקורת של 1.0 כוכב מעניקה משקל שלילי ($-0.6$).
2. **מכפיל מובהקות חברים (Friendship Multiplier):**
   אלבומים שדורגו בציונים גבוהים על ידי משתמשים שהמשתמש עוקב אחריהם מקבלים בונוס התאמה של $+25\%$.
3. **חישוב ציון התאמה (Match Percentage):**
   עבור כל אלבום פוטנציאלי בקטלוג שטרם נשמע, מחושב ציון סופי המנורמל לטווח של $70\% - 99\%$.
4. **מחולל נימוק מילולי אינטליגנטי (AI Reasoning Generator):**
   המנוע יוצר באופן דינמי הסבר טקסטואלי מנומק המוצג למשתמש (למשל: *"בהתבסס על אהבתך לרוק מתקדם ולאלבומים של Pink Floyd"*).
5. **מנוע מצבי רוח (Mood Prompt Engine):**
   המערכת ממפה מילות מפתח מטקסט חופשי (למשל: "לילה", "אנרגטי", "רוגע", "עצוב") לקבוצות ז'אנרים ומקצבים תואמים.

### 8.2 ניהול מטמון תמונות זיכרון מבוסס LRU Cache (`ImageLoader`)
- הקצאת זיכרון: המערכת בודקת את הזיכרון המרבי שהוקצה ל-JVM באמצעות `Runtime.getRuntime().maxMemory()` ומקצה בדיוק $\frac{1}{8}$ ממנו עבור ה-`LruCache`.
- בעת בקשת טעינה של עטיפת אלבום:
  1. בדיקה האם התמונה קיימת בזיכרון המטמון (`memoryCache.get(url)`). אם כן (Cache Hit), היא מוצגת מידית.
  2. אם אינה קיימת (Cache Miss), נשלחת משימה ל-`ExecutorService` (בעל 4 Threads), התמונה מורדת באמצעות `HttpURLConnection`, מומרת ל-`Bitmap`, נשמרת במטמון ומוצגת ב-ImageView בשרשור הראשי באמצעות `Handler` יחד עם אנימציית `AlphaAnimation` רכה.

### 8.3 תקשורת רשת ואינטגרציית REST API (`ItunesApiClient`)
- ביצוע פניות HTTP GET מוצפנות ל-`https://itunes.apple.com/search`.
- קידוד פרמטרים ב-UTF-8 באמצעות `URLEncoder.encode()`.
- קריאת הזרם באמצעות `BufferedReader`, המרה ל-`JSONObject` ושליפת מערך ה-`results`.
- המרה אוטומטית של רשומות ה-JSON לאובייקטי `Song`, `Album` ו-`Artist` ב-Java.

### 8.4 שירות רקע והתראות מערכת (`SonoraSyncService` & Notifications)
- שירות אנדרואיד (`Service`) הפועל ברקע גם כאשר האפליקציה אינה פתוחה בחזית.
- השירות מאזין לאירועים מתוזמנים ומבצע סנכרון התראות חדשות (לייקים, תגובות ועוקבים).
- יצירת `NotificationChannel` ברמת `IMPORTANCE_DEFAULT` ותמיכה מלאה ב-Android 13+ (הרשאת `POST_NOTIFICATIONS`).
- יצירת התראה עשירה עם `NotificationCompat.Builder`, סמל האפליקציה ו-`PendingIntent` המוביל ישירות למסך ההתראות.

### 8.5 מנגנון השמעת Preview של 30 שניות (`AudioPreviewPlayer`)
- מימוש מעטפת Singleton סביב רכיב `MediaPlayer` של Android.
- הגדרת תכונות שמע `AudioAttributes.CONTENT_TYPE_MUSIC` ו-`USAGE_MEDIA`.
- טיפול באסינכרוניות באמצעות `setOnPreparedListener` ו-`setOnCompletionListener`.
- תמיכה בהשהיה (Pause), חידוש (Resume), ומעבר אוטומטי בין שירים תוך עדכון ה-UI באמצעות `PlaybackListener`.

### 8.6 מנגנון קרוסלת "Popular with Friends"
- יישום חדשני של גלילה אופקית בראש הפיד.
- שילוב עטיפת האלבום, אווטאר החבר שהאזין לאלבום, ופיל דירוג מעוצב בצבע ירוק Letterboxd (למשל: `★ 4.5`).
- לחיצה על הכרטיסייה פותחת ישירות את עמוד האלבום המלא, ולחיצה על אווטאר החבר פותחת את עמוד הפרופיל שלו.

---

## 9. פרק 8: מדריך למשתמש ותיאור מסכי המערכת

| שם המסך | רכיבי ממשק מרכזיים | תיאור תפקיד ופונקציונליות |
| :--- | :--- | :--- |
| **מסך פתיחה (SplashActivity)** | `ImageView` (לוגו מונפש), `ProgressBar` | בדיקת Session שמור; ניתוב אוטומטי למסך הראשי או למסך ההתחברות. |
| **מסך התחברות (AuthActivity)** | `TextInputLayout`, `TextInputEditText`, `MaterialButton` | מסך כניסה והרשמה עם בדיקת ולידציה מלאה וכפתור כניסה מהירה למשתמש הדגמה. |
| **פיד חברתי (FeedFragment)** | `RecyclerView` אופקי, `RecyclerView` אנכי, כפתורי לייק ותגובה | בחלק העליון קרוסלת **"Popular with Friends"** המציגה את אלבומי החברים בעיצוב כרטיסיות מרהיב. מתחתיה פיד כרונולוגי של ביקורות אחרונות עם מוני לייקים מונפשים. |
| **גילוי וחיפוש (DiscoverFragment)** | `SearchView`, `ChipGroup`, `RecyclerView`, לחצן חיפוש ברשת | חיפוש רב-ממדי בקטלוג המקומי וטעינה ישירה של מיליוני שירים מ-iTunes API בזמן אמת. |
| **פרטי יצירה (MusicDetailActivity)** | `ImageView` (עטיפה גדולה), `TextView` (פרטים), `RatingHistogramView`, `ExtendedFloatingActionButton` | הצגת פרטי שיר/אלבום, רשימת רצועות, נגן תצוגה מקדימה (30 שניות), התפלגות דירוגים גרפית, וכפתור לפתיחת דיאלוג ביקורת. |
| **יומן האזנות (DiaryFragment)** | `RecyclerView` מקובץ לפי חודשים ושנים, תג Re-listen ירוק | יומן האזנות אישי כרונולוגי המציג כל אלבום שנשמע, תאריך מדויק, כוכבי דירוג וחיווי האזנה חוזרת. |
| **המלצות AI (AIRecommendationsFragment)** | `CardView`, מחווני אחוזי התאמה, שורת מצב רוח | המלצות מותאמות אישית המנתחות את הטעם המוזיקלי של המשתמש ומציגות נימוק מילולי לצד מחולל מצבי רוח. |
| **פרופיל אישי (ProfileFragment)** | `CircleImageView`, גריד 4 האלבומים האהובים, מוני עוקבים, כרטיסיות רשימות/ביקורות | תצוגת פרופיל מלאה בסגנון Letterboxd, בחירת תמונת פרופיל מהגלריה, ועריכת פרטים אישיים. |
| **התראות (NotificationsActivity)** | `RecyclerView`, `Toolbar` עם חיווי קריאה | הצגת היסטוריית התראות (מי סימן לייק, מי הגיב, מי עקב אחריך והמלצות חדשות). |
| **פרטי רשימה (ListDetailActivity)** | `RecyclerView`, אפשרות הוספה/הסרה של פריטים | צפייה ברשימות השמעה אישיות וציבוריות. |

---

## 10. פרק 9: בדיקות תוכנה ואימות (Software Testing & QA)

במהלך פיתוח המערכת בוצעו בדיקות קפדניות במגוון תרחישים:
1. **בדיקות מסד נתונים וטרנזקציות:**
   - בדיקת יצירת ביקורת ואימות שממוצע הדירוגים בטבלת `music_items` מתעדכן מיידית בצורה אטומית.
   - אימות מניעת כפילות לייקים באמצעות מפתח מורכב בטבלת `review_likes`.
2. **בדיקות עומסים וזיכרון (Memory Leak & Stress Testing):**
   - גלילה מהירה ורציפה של מאות פריטים ב-`RecyclerView` לבדיקת יציבות ה-`ImageLoader`. נצפה כי תפיסת הזיכרון מתייצבת תחת גבול ה-`LruCache` ללא קריסות `OutOfMemoryError`.
3. **בדיקות תקשורת ו-Offline:**
   - בדיקת האפליקציה במצב טיסה: כל הנתונים המקומיים (פיד, יומן, פרופיל) נטענים בהצלחה מ-SQLite, וחיפוש ברשת מציג הודעת שגיאה ידידותית למשתמש ללא קריסה.
4. **בדיקות תאימות ומסכים:**
   - בדיקת האפליקציה על מגוון גדלי מסכים, רזולוציות, וגרסאות אנדרואיד (החל מ-Android 8.0 ועד Android 14+).

---

## 11. פרק 10: סיכום אישי, רפלקציה ומבט לעתיד

תהליך פיתוח פרויקט **SONORA** היווה עבורי חוויה מעצימה, מאתגרת ומלמדת המשלבת תיאוריה תכנותית עמוקה עם יישום מעשי מודרני בעולם המובייל.

במהלך העבודה על הפרויקט העמקתי בנושאים מתקדמים רבים:
- הבנת החשיבות של ארכיטקטורה נכונה והפרדת שכבות (Repository, MVVM principles).
- התמודדות עם אתגרי ריבוי נימים (Multithreading) וסנכרון בין תהליכי רקע ל-UI Thread.
- תכנון מסד נתונים יחסי מורכב הכולל 9 טבלאות ושאילתות `JOIN` מתקדמות.
- יישום אלגוריתמי AI ופתרונות זיכרון מטמון מבוססי `LruCache`.

**כיווני פיתוח עתידיים:**
1. הוספת אינטגרציה ישירה עם Spotify SDK להשמעת שירים מלאים ישירות מתוך האפליקציה.
2. פיתוח מנוע המלצות מבוסס מודלי שפה (LLM) לניתוח טקסטואלי של ביקורות משתמשים.
3. הוספת תמיכה ב-Widgets למסך הבית של המכשיר להצגת 4 האלבומים האהובים וההאזנה האחרונה ביומן.

---

## 12. פרק 11: ביבליוגרפיה ומקורות מידע (APA)

1. Android Developers. (2024). *Guide to app architecture*. Retrieved from https://developer.android.com/topic/architecture
2. Android Developers. (2024). *Save data using SQLite*. Retrieved from https://developer.android.com/training/data-storage/sqlite
3. Apple Inc. (2024). *iTunes Search API: Affiliate resources*. Retrieved from https://developer.apple.com/library/archive/documentation/AudioVideo/Conceptual/iTuneSearchAPI/
4. Bloch, J. (2018). *Effective Java* (3rd ed.). Addison-Wesley Professional.
5. Gamma, E., Helm, R., Johnson, R., & Vlissides, J. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*. Addison-Wesley.
6. Google. (2024). *Material Design 3 Guidelines*. Retrieved from https://m3.material.io
7. משרד החינוך – הפיקוח על הוראת מדעי המחשב. (2024). *מחוון להערכת פרויקט גמר במדעי המחשב והנדסת תוכנה (5 יח"ל)*. מדינת ישראל.
