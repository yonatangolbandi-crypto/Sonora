using System;
using System.IO;
using System.Text;
using System.Windows.Forms;

class Program
{
    [STAThread]
    static void Main()
    {
        string html = @"<!DOCTYPE html>
<html lang=""he"" dir=""rtl"">
<head><meta charset=""utf-8""></head>
<body>
<table border=""1"" style=""border-collapse: collapse; font-family: Arial, sans-serif; direction: rtl; width: 100%;"">
  <thead>
    <tr style=""background-color: #1e293b; color: white; font-weight: bold; text-align: center;"">
      <th style=""padding: 10px; width: 50px;"">שבוע</th>
      <th style=""padding: 10px; width: 110px;"">תאריכים</th>
      <th style=""padding: 10px; text-align: right;"">משימות שבועיות (Issues)</th>
      <th style=""padding: 10px; width: 60px;"">שעות</th>
      <th style=""padding: 10px; width: 130px;"">מצב / הערות</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">1</td>
      <td style=""padding: 8px; text-align: center;"">11.10–17.10</td>
      <td style=""padding: 8px;"">הקמת פרויקט Android Studio, חיבור ל-GitHub, בניית מחלקות המודל הבסיסיות (MusicItem, Song, Album, Artist).</td>
      <td style=""padding: 8px; text-align: center;"">5</td>
      <td style=""padding: 8px; text-align: center; background-color: #dcfce7; color: #166534; font-weight: bold;"">סיימתי (ירוק)</td>
    </tr>
    <tr style=""background-color: #f8fafc;"">
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">2</td>
      <td style=""padding: 8px; text-align: center;"">18.10–24.10</td>
      <td style=""padding: 8px;"">עיצוב 6 מסכי המערכת המלאים ב-Stitch/Figma, הגדרת פלטת צבעים, טיפוגרפיה ותפריט ניווט תחתון צף.</td>
      <td style=""padding: 8px; text-align: center;"">5</td>
      <td style=""padding: 8px; text-align: center; background-color: #dcfce7; color: #166534; font-weight: bold;"">סיימתי (ירוק)</td>
    </tr>
    <tr>
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">3</td>
      <td style=""padding: 8px; text-align: center;"">25.10–31.10</td>
      <td style=""padding: 8px;"">הקמת מסד נתונים מקומי SQLite (מחלקת SonoraDatabaseHelper עם 9 טבלאות) ויצירת נתוני הדגמה (Seeding).</td>
      <td style=""padding: 8px; text-align: center;"">5</td>
      <td style=""padding: 8px; text-align: center; background-color: #ffedd5; color: #9a3412; font-weight: bold;"">עובד (כתום)</td>
    </tr>
    <tr style=""background-color: #f8fafc;"">
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">4</td>
      <td style=""padding: 8px; text-align: center;"">01.11–07.11</td>
      <td style=""padding: 8px;"">מימוש שכבת הנתונים SonoraRepository, הפעלת Thread Pool ב-ExecutorService וחזרה ל-UI Thread עם Handler.</td>
      <td style=""padding: 8px; text-align: center;"">5</td>
      <td style=""padding: 8px; text-align: center; background-color: #fef9c3; color: #854d0e; font-weight: bold;"">בתכנון (צהוב)</td>
    </tr>
    <tr>
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">5</td>
      <td style=""padding: 8px; text-align: center;"">08.11–14.11</td>
      <td style=""padding: 8px;""><strong>מסך 1 (Home Feed):</strong> מימוש FeedFragment – קרוסלה אופקית Popular with Friends ופיד ביקורות עם לייקים חיים.</td>
      <td style=""padding: 8px; text-align: center;"">5</td>
      <td style=""padding: 8px; text-align: center; background-color: #fef9c3; color: #854d0e; font-weight: bold;"">בתכנון (צהוב)</td>
    </tr>
    <tr style=""background-color: #f8fafc;"">
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">6</td>
      <td style=""padding: 8px; text-align: center;"">15.11–21.11</td>
      <td style=""padding: 8px;""><strong>מסך 3 (Search & Discover):</strong> שורת חיפוש, פילטרים (All/Tracks/Albums/Artists), מצעד שירים מובילים וכרטיסיות ז'אנרים.</td>
      <td style=""padding: 8px; text-align: center;"">5</td>
      <td style=""padding: 8px; text-align: center; background-color: #fef9c3; color: #854d0e; font-weight: bold;"">בתכנון (צהוב)</td>
    </tr>
    <tr>
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">7</td>
      <td style=""padding: 8px; text-align: center;"">22.11–28.11</td>
      <td style=""padding: 8px;""><strong>מסך 2 (Album Detail):</strong> עטיפת תקליט, היסטוגרמת התפלגות ציונים (1–5 כוכבים) ורשימת רצועות (Tracklist).</td>
      <td style=""padding: 8px; text-align: center;"">5</td>
      <td style=""padding: 8px; text-align: center; background-color: #fef9c3; color: #854d0e; font-weight: bold;"">בתכנון (צהוב)</td>
    </tr>
    <tr style=""background-color: #f8fafc;"">
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">8</td>
      <td style=""padding: 8px; text-align: center;"">29.11–05.12</td>
      <td style=""padding: 8px;""><strong>מסך 4 (Track Dossier):</strong> פרטי שיר בודד, קישור לאלבום אב, דירוג אישי וביקורות ספציפיות לשיר.</td>
      <td style=""padding: 8px; text-align: center;"">4</td>
      <td style=""padding: 8px; text-align: center; background-color: #fef9c3; color: #854d0e; font-weight: bold;"">בתכנון (צהוב)</td>
    </tr>
    <tr>
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">9</td>
      <td style=""padding: 8px; text-align: center;"">06.12–12.12</td>
      <td style=""padding: 8px;""><strong>מסך 5 (Log Music Modal):</strong> כפתור ה-FAB המרכזי – טוגל אלבום/שיר, בחירת כוכבים, סימון Relisten, ביקורת ותגיות.</td>
      <td style=""padding: 8px; text-align: center;"">5</td>
      <td style=""padding: 8px; text-align: center; background-color: #fef9c3; color: #854d0e; font-weight: bold;"">המשימה המרכזית</td>
    </tr>
    <tr style=""background-color: #f8fafc;"">
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">10</td>
      <td style=""padding: 8px; text-align: center;"">13.12–19.12</td>
      <td style=""padding: 8px;"">שמירה בטרנזקציית SQLite (עדכון reviews ו-diary_entries במקביל) + ספר פרויקט (תרשים מחלקות UML).</td>
      <td style=""padding: 8px; text-align: center;"">4</td>
      <td style=""padding: 8px; text-align: center; background-color: #fef9c3; color: #854d0e; font-weight: bold;"">חנוכה – שבוע קל</td>
    </tr>
    <tr>
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">11</td>
      <td style=""padding: 8px; text-align: center;"">20.12–26.12</td>
      <td style=""padding: 8px;""><strong>מסך 6 (Profile & Diary):</strong> כרטיס פרופיל, 4 קוביות מדדים, רשת Favorite 4 וציר זמן יומן האזנות כרונולוגי.</td>
      <td style=""padding: 8px; text-align: center;"">5</td>
      <td style=""padding: 8px; text-align: center; background-color: #fef9c3; color: #854d0e; font-weight: bold;"">בתכנון (צהוב)</td>
    </tr>
    <tr style=""background-color: #f8fafc;"">
      <td style=""padding: 8px; text-align: center; font-weight: bold;"">12</td>
      <td style=""padding: 8px; text-align: center;"">27.12–01.01</td>
      <td style=""padding: 8px;"">אינטגרציית Web API (שליפת שירים מ-iTunes), בדיקות קלט ומניעת קריסות (QA) + 3 שעות רזרבה.</td>
      <td style=""padding: 8px; text-align: center;"">6</td>
      <td style=""padding: 8px; text-align: center; background-color: #dbeafe; color: #1e40af; font-weight: bold;"">הגשת 80%! 🎯</td>
    </tr>
    <tr style=""background-color: #f1f5f9; font-weight: bold;"">
      <td colspan=""3"" style=""padding: 10px; text-align: left;"">סה""כ שעות עבודה עד הגשת 80%:</td>
      <td style=""padding: 10px; text-align: center;"">59</td>
      <td style=""padding: 10px; text-align: center;"">(56 + 3 רזרבה)</td>
    </tr>
  </tbody>
</table>
</body>
</html>";

        // Build standard CF_HTML format
        string header = 
@"Version:0.9
StartHTML:<<<<<<<1
EndHTML:<<<<<<<2
StartFragment:<<<<<<<3
EndFragment:<<<<<<<4
";
        string startFragment = "<!--StartFragment-->";
        string endFragment = "<!--EndFragment-->";

        string fullHtml = html;
        int fragmentStart = fullHtml.IndexOf("<body>") + 6;
        int fragmentEnd = fullHtml.IndexOf("</body>");
        string fragment = fullHtml.Substring(fragmentStart, fragmentEnd - fragmentStart);

        string combined = header + fullHtml.Substring(0, fragmentStart) + startFragment + fragment + endFragment + fullHtml.Substring(fragmentEnd);

        // Replace offsets
        byte[] utf8Bytes = Encoding.UTF8.GetBytes(combined);
        int startHtmlPos = Encoding.UTF8.GetByteCount(header);
        int endHtmlPos = utf8Bytes.Length;
        int startFragPos = Encoding.UTF8.GetByteCount(header + fullHtml.Substring(0, fragmentStart) + startFragment);
        int endFragPos = Encoding.UTF8.GetByteCount(header + fullHtml.Substring(0, fragmentStart) + startFragment + fragment);

        string dummy = combined.Replace("<<<<<<<1", startHtmlPos.ToString("D8"))
                               .Replace("<<<<<<<2", endHtmlPos.ToString("D8"))
                               .Replace("<<<<<<<3", startFragPos.ToString("D8"))
                               .Replace("<<<<<<<4", endFragPos.ToString("D8"));

        DataObject dataObj = new DataObject();
        dataObj.SetData(DataFormats.Html, dummy);
        dataObj.SetData(DataFormats.Text, "שבוע\tתאריכים\tמשימות שבועיות (Issues)\tשעות\tמצב / הערות\n");
        Clipboard.SetDataObject(dataObj, true);
        Console.WriteLine("CLIPBOARD_SET_SUCCESS");
    }
}
