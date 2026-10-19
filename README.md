# 10. DocumentReminder – terminy ważnych dokumentów
Aplikacja przypomina o terminach ważności dokumentów, certyfikatów, polis, gwarancji i innych zobowiązań

### Zakres funkcjonalny
-	kategorie dokumentów
-	daty wydania i ważności
- własne terminy przypomnień
-	status dokumentu
-	historia odnowień
-	filtrowanie dokumentów wygasających

### Makiety (figma)

![Makieta](ekrany_figma.png)

### Baza danych:
Baza składa się z trzech tabel:
Dokumenty: Zawiera ogólne informacje o dokumencie np. Datę wygaśnięcia i treść.
Dokumenty_Historia: Przechowuje całą historię dokumentu, wszystkie zmiany, odnowienia i wygaśnięcia.
Zaplanowane_Przypomnienia: Zawiera informacje o zaplanowanych powiadomieniach, np. treść lub datę.

### Dokumenty: 
id | int | auto_increment | primary_key

Tytuł | string

Opis | string

Kategorie | string

Data_wydania | date

Data_wygasniecia | date


### Zaplanowane_przypomnienia:
id | int | auto_increment | primary_key

id_dokumentu | int | foreign_key -> Dokumenty.id

Data wydania | date 

Status | string


### Dokument_Historia:
id | int | auto_increment | primary_key

idDokumentu | int | foreign_key -> Dokumenty.id

Data_zmiany | date

Tresc_zmiany | string

![Baza Danych Schemat](dbdesign_screen.png)

