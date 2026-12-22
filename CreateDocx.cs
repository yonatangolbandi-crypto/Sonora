using System;
using System.IO;

class Program
{
    static void Main()
    {
        Type wordType = Type.GetTypeFromProgID("Word.Application");
        if (wordType == null) return;
        
        dynamic word = Activator.CreateInstance(wordType);
        word.Visible = false;
        try
        {
            dynamic doc = word.Documents.Add();
            
            dynamic p = doc.Paragraphs.Add();
            p.Range.Text = "תכנית זמנים שבועית לפרויקט Sonora (עד הגשת 80% - 01.01.2027)\nשם התלמיד: יונתן כהן | שאלון 883589 | מגמת הנדסת תוכנה\n";
            p.Range.Font.Name = "Arial";
            p.Range.Font.Size = 13;
            p.Range.Font.Bold = 1;
            p.Range.ParagraphFormat.ReadingOrder = 0; // RTL
            p.Range.ParagraphFormat.Alignment = 2; // Right
            p.Range.InsertParagraphAfter();
            
            dynamic range = doc.Paragraphs.Add().Range;
            dynamic table = doc.Tables.Add(range, 14, 5);
            table.Borders.Enable = 1;
            table.TableDirection = 0; // RTL
            
            string[] headers = new string[] { "שבוע", "תאריכים", "משימות שבועיות (Issues)", "שעות", "מצב / הערות" };
            for (int c = 1; c <= 5; c++)
            {
                dynamic cell = table.Cell(1, c);
                cell.Range.Text = headers[c - 1];
                cell.Range.Font.Bold = 1;
                cell.Range.Font.Name = "Arial";
                cell.Range.Font.Size = 10;
                cell.Range.ParagraphFormat.Alignment = 1; // Center
                cell.Shading.BackgroundPatternColor = 0xD9D9D9;
            }
            
            string[][] rows = new string[][] {
                new string[] { "1", "11.10–17.10", "הקמת פרויקט Android Studio, חיבור ל-GitHub, בניית מחלקות המודל הבסיסיות (MusicItem, Song, Album, Artist).", "5", "סיימתי (ירוק)" },
                new string[] { "2", "18.10–24.10", "עיצוב 6 מסכי המערכת המלאים ב-Stitch/Figma, הגדרת פלטת צבעים, טיפוגרפיה ותפריט ניווט תחתון צף.", "5", "סיימתי (ירוק)" },
                new string[] { "3", "25.10–31.10", "הקמת מסד נתונים מקומי SQLite (מחלקת SonoraDatabaseHelper עם 9 טבלאות) ויצירת נתוני הדגמה (Seeding).", "5", "עובד (כתום)" },
                new string[] { "4", "01.11–07.11", "מימוש שכבת הנתונים SonoraRepository, הפעלת Thread Pool ב-ExecutorService וחזרה ל-UI Thread עם Handler.", "5", "בתכנון (צהוב)" },
                new string[] { "5", "08.11–14.11", "מסך 1 (Home Feed): מימוש FeedFragment – קרוסלה אופקית Popular with Friends ופיד ביקורות עם לייקים חיים.", "5", "בתכנון (צהוב)" },
                new string[] { "6", "15.11–21.11", "מסך 3 (Search & Discover): שורת חיפוש, פילטרים (All/Tracks/Albums/Artists), מצעד שירים מובילים וכרטיסיות ז'אנרים.", "5", "בתכנון (צהוב)" },
                new string[] { "7", "22.11–28.11", "מסך 2 (Album Detail): עטיפת תקליט, היסטוגרמת התפלגות ציונים (1–5 כוכבים) ורשימת רצועות (Tracklist).", "5", "בתכנון (צהוב)" },
                new string[] { "8", "29.11–05.12", "מסך 4 (Track Dossier): פרטי שיר בודד, קישור לאלבום אב, דירוג אישי וביקורות ספציפיות לשיר.", "4", "בתכנון (צהוב)" },
                new string[] { "9", "06.12–12.12", "מסך 5 (Log Music Modal): כפתור ה-FAB המרכזי – טוגל אלבום/שיר, בחירת כוכבים, סימון Relisten, ביקורת ותגיות.", "5", "המשימה המרכזית (צהוב)" },
                new string[] { "10", "13.12–19.12", "שמירה בטרנזקציית SQLite (עדכון reviews ו-diary_entries במקביל) + ספר פרויקט (תרשים מחלקות UML).", "4", "חנוכה – שבוע קל" },
                new string[] { "11", "20.12–26.12", "מסך 6 (Profile & Diary): כרטיס פרופיל, 4 קוביות מדדים, רשת Favorite 4 וציר זמן יומן האזנות כרונולוגי.", "5", "בתכנון (צהוב)" },
                new string[] { "12", "27.12–01.01", "אינטגרציית Web API (שליפת שירים מ-iTunes), בדיקות קלט ומניעת קריסות (QA) + 3 שעות רזרבה.", "6", "הגשת 80%! 🎯" }
            };
            
            for (int r = 0; r < rows.Length; r++)
            {
                for (int c = 1; c <= 5; c++)
                {
                    dynamic cell = table.Cell(r + 2, c);
                    cell.Range.Text = rows[r][c - 1];
                    cell.Range.Font.Name = "Arial";
                    cell.Range.Font.Size = 9.5;
                    if (c == 1 || c == 4 || c == 5)
                        cell.Range.ParagraphFormat.Alignment = 1; // Center
                    else
                        cell.Range.ParagraphFormat.Alignment = 2; // Right
                }
            }
            
            dynamic sumCell = table.Cell(14, 1);
            sumCell.Range.Text = "סה\"כ שעות עבודה:";
            sumCell.Range.Font.Bold = 1;
            table.Cell(14, 4).Range.Text = "59";
            table.Cell(14, 4).Range.Font.Bold = 1;
            table.Cell(14, 5).Range.Text = "(56 + 3 רזרבה)";
            
            string outPath = @"c:\Users\comp\AndroidStudioProjects\Sonora\Sonora_Schedule_80.docx";
            doc.SaveAs(outPath);
            Console.WriteLine("DOCX_SAVED_OK");
        }
        finally
        {
            word.Quit(false);
        }
    }
}
