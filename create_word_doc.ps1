$ErrorActionPreference = "Stop"

$word = New-Object -ComObject Word.Application
$word.Visible = $false

try {
    $doc = $word.Documents.Add()
    
    # Title
    $range = $doc.Range()
    $range.Text = "תכנית זמנים שבועית לפרויקט Sonora (עד הגשת 80% - 01.01.2027)`nשם התלמיד: יונתן כהן | שאלון 883589 | מגמת הנדסת תוכנה`n`n"
    $range.Font.Name = "Arial"
    $range.Font.Size = 14
    $range.Font.Bold = $true
    $range.ParagraphFormat.ReadingOrder = 0 # RTL
    $range.ParagraphFormat.Alignment = 2 # Right
    
    # Move to end
    $endPos = $doc.Content.End - 1
    $tableRange = $doc.Range($endPos, $endPos)
    
    # Create Table: 14 rows, 5 columns
    $table = $doc.Tables.Add($tableRange, 14, 5)
    $table.Borders.Enable = $true
    $table.TableDirection = 0 # wdTableDirectionRightToLeft
    
    # Column Headers
    $headers = @("שבוע", "תאריכים", "משימות שבועיות (Issues)", "שעות", "מצב / הערות")
    for ($c = 1; $c -le 5; $c++) {
        $cell = $table.Cell(1, $c)
        $cell.Range.Text = $headers[$c - 1]
        $cell.Range.Font.Bold = $true
        $cell.Range.Font.Size = 11
        $cell.Range.ParagraphFormat.Alignment = 1 # Center
        $cell.Shading.BackgroundPatternColor = 0x1E293B
        $cell.Range.Font.Color = 0xFFFFFF
    }
    
    $rows = @(
        @("1", "11.10–17.10", "הקמת פרויקט Android Studio, חיבור ל-GitHub, בניית מחלקות המודל הבסיסיות (MusicItem, Song, Album, Artist).", "5", "סיימתי (ירוק)"),
        @("2", "18.10–24.10", "עיצוב 6 מסכי המערכת המלאים ב-Stitch/Figma, הגדרת פלטת צבעים, טיפוגרפיה ותפריט ניווט תחתון צף.", "5", "סיימתי (ירוק)"),
        @("3", "25.10–31.10", "הקמת מסד נתונים מקומי SQLite (מחלקת SonoraDatabaseHelper עם 9 טבלאות) ויצירת נתוני הדגמה (Seeding).", "5", "עובד (כתום)"),
        @("4", "01.11–07.11", "מימוש שכבת הנתונים SonoraRepository, הפעלת Thread Pool ב-ExecutorService וחזרה ל-UI Thread עם Handler.", "5", "בתכנון (צהוב)"),
        @("5", "08.11–14.11", "מסך 1 (Home Feed): מימוש FeedFragment – קרוסלה אופקית Popular with Friends ופיד ביקורות עם לייקים חיים.", "5", "בתכנון (צהוב)"),
        @("6", "15.11–21.11", "מסך 3 (Search & Discover): שורת חיפוש, פילטרים (All/Tracks/Albums/Artists), מצעד שירים מובילים וכרטיסיות ז'אנרים.", "5", "בתכנון (צהוב)"),
        @("7", "22.11–28.11", "מסך 2 (Album Detail): עטיפת תקליט, היסטוגרמת התפלגות ציונים (1–5 כוכבים) ורשימת רצועות (Tracklist).", "5", "בתכנון (צהוב)"),
        @("8", "29.11–05.12", "מסך 4 (Track Dossier): פרטי שיר בודד, קישור לאלבום אב, דירוג אישי וביקורות ספציפיות לשיר.", "4", "בתכנון (צהוב)"),
        @("9", "06.12–12.12", "מסך 5 (Log Music Modal): כפתור ה-FAB המרכזי – טוגל אלבום/שיר, בחירת כוכבים, סימון Relisten, ביקורת ותגיות.", "5", "המשימה המרכזית (צהוב)"),
        @("10", "13.12–19.12", "שמירה בטרנזקציית SQLite (עדכון reviews ו-diary_entries במקביל) + ספר פרויקט (תרשים מחלקות UML).", "4", "חנוכה – שבוע קל"),
        @("11", "20.12–26.12", "מסך 6 (Profile & Diary): כרטיס פרופיל, 4 קוביות מדדים, רשת Favorite 4 וציר זמן יומן האזנות כרונולוגי.", "5", "בתכנון (צהוב)"),
        @("12", "27.12–01.01", "אינטגרציית Web API (שליפת שירים מ-iTunes), בדיקות קלט ומניעת קריסות (QA) + 3 שעות רזרבה.", "6", "הגשת 80%! 🎯")
    )
    
    for ($r = 0; $r -lt $rows.Length; $r++) {
        $rowData = $rows[$r]
        $rowNum = $r + 2
        for ($c = 1; $c -le 5; $c++) {
            $cell = $table.Cell($rowNum, $c)
            $cell.Range.Text = $rowData[$c - 1]
            $cell.Range.Font.Size = 10
            $cell.Range.Font.Name = "Arial"
            if ($c -eq 1 -or $c -eq 4 -or $c -eq 5) {
                $cell.Range.ParagraphFormat.Alignment = 1 # Center
            } else {
                $cell.Range.ParagraphFormat.Alignment = 2 # Right
            }
        }
    }
    
    # Summary Row
    $sumCell = $table.Cell(14, 1)
    $sumCell.Range.Text = "סה`"כ שעות עבודה עד הגשת 80%:"
    $sumCell.Range.Font.Bold = $true
    $table.Cell(14, 4).Range.Text = "59"
    $table.Cell(14, 4).Range.Font.Bold = $true
    $table.Cell(14, 4).Range.ParagraphFormat.Alignment = 1
    $table.Cell(14, 5).Range.Text = "(56 + 3 רזרבה)"
    $table.Cell(14, 5).Range.ParagraphFormat.Alignment = 1

    $outPath = "c:\Users\comp\AndroidStudioProjects\Sonora\Sonora_Schedule_80.docx"
    $doc.SaveAs([ref]$outPath, [ref]16) # 16 = wdFormatDocumentDefault (.docx)
    Write-Output "Successfully saved $outPath"
}
finally {
    if ($doc) { $doc.Close([ref]$false) }
    $word.Quit()
}
