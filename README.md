# Dokumentacja Projektu: DocumentReminder
Skład Zespołu: Łukasz Hebel, Kacper Kolator

## Opis problemu, celu i grupy docelowej
### Problem:
Przeoczanie terminów ważności istotnych dokumentów (dowody osobiste, polisy, certyfikaty, gwarancje)
### Cel:
Stworzenie aplikacji DocumentReminder do automatycznego monitorowania dat wygaśnięcia, wysyłania wyprzedzających powiadomień oraz zarządzania odnowieniami i historią wpisów.
### Grupa docelowa:
Osoby zarządzające dokumentami domowymi oraz małe firmy i specjaliści monitorujący licencje oraz certyfikaty.

## Wymagania funkcjonalne i niefunkcjonalne
### Wymagania funkcjonalne:
- Dodawanie, edycja i usuwanie dokumentów.
- Kategoryzacja oraz harmonogramowanie przypomnień.
- Prowadzenie historii zmian i odnowień.
### Wymagania niefunkcjonalne:
- Bezpieczeństwo i ochrona danych osobowych.
- Niezawodność i terminowość doręczania powiadomień.
- Przejrzysty i responsywny interfejs użytkownika.
## Zakres podstawowy oraz wykonane funkcje dodatkowe
### Zakres podstawowy:
- Zarządzanie rejestrem dokumentów.
- Wysyłanie powiadomień o nadchodzących terminach.
- Panel z podglądem wygasających dokumentów.
### Funkcje dodatkowe:
- Dziennik historii zdarzeń i zmian (Dokumenty_Historia).
- Modal do szybkiego odnawiania terminów ważności.
## Przypadki użycia
- Dodanie nowego dokumentu: Użytkownik wprowadza dane dokumentu, system go zapisuje i tworzy harmonogram przypomnień.
- Odnowienie dokumentu: Użytkownik podaje nową datę wygaśnięcia w formularzu odnowienia, a system aktualizuje termin i rejestruje wpis w historii.
- Obsługa powiadomienia: System wykrywa zbliżający się termin na podstawie zaplanowanych przypomnień i generuje alert dla użytkownika.


### Makiety (figma)

![Makieta](ekrany_figma.png)

# Baza danych:
Baza składa się z trzech tabel:
### Dokumenty: Zawiera ogólne informacje o dokumencie np. Datę wygaśnięcia i treść.
### Dokumenty_Historia: Przechowuje całą historię dokumentu, wszystkie zmiany, odnowienia i wygaśnięcia.
### Zaplanowane_Przypomnienia: Zawiera informacje o zaplanowanych powiadomieniach, np. treść lub datę.

## Dokumenty: 
- id | int | auto_increment | primary_key
- Tytuł | string
- Opis | string
- Kategorie | string
- Data_wydania | date
- Data_wygasniecia | date

## Zaplanowane_przypomnienia:
- id | int | auto_increment | primary_key
- id_dokumentu | int | foreign_key -> Dokumenty.id
- Data wyslania | date 
- Status | string

## Dokument_Historia:
- id | int | auto_increment | primary_key
- idDokumentu | int | foreign_key -> Dokumenty.id
- Data_zmiany | date
- Tresc_zmiany | string


![Baza Danych Schemat](dbdesign_screen.png)


# Ekrany:
## Ekran główny - Wyświetlają się na nim dokumenty wraz z ich statutami, statystyki z ilościami dokumentów będące podzielone poszczególne bliskości wygaśnięcia, przycisk do dodawania nowego dokumentu:
### Zdarzenia:
- Po kliknięciu w przycisk “Dodaj dokument” użytkownik przechodzi do ekranu z dodawaniem dokumentu.
- Po kliknięciu w któryś z dokumentów użytkownik przechodzi do informacji szczegółowych dotyczących ów dokumentu.
	
## Dodawanie dokumentu - Ekran zawiera formularz z polami na wpisanie nazwy, opisu, kategorii, daty wydania i wygaśnięcia dokumentu oraz przycisku “Dodaj” który zapisuje dokument do bazy danych:
### Zdarzenia:
- Po kliknięciu przycisku “Dodaj” użytkownik zostaje przekierowany do ekranu głównego.

## Szczegóły dokumentu - Na ekranie wyświetlają się szczegóły dokumentu, takie jak opis, status, kategoria, data wydania i wygaśnięcia, ale też historia dokumentu składająca się np. z daty dodania lub edytowania dokumentu. Jest też panel do zarządzania dokumentem składający się z przycisków “Odnów”, “Edytuj” ,”Usuń”, oraz przycisk “Wróć”
	### Zdarzenia:
- Przycisk Odnów: Wyskakuje dialog do wpisania nowej daty wygaśnięcia.
- Przycisk Edytuj: Przenosi użytkownika do ekranu edytowania dokumentu.
- Przycisk Usuń: Usuwa dokument z bazy danych.
- Przycisk Wróć: Prowadzi użytkownika do ekranu głównego.
 
## Szczegóły dokumentu / popup z formularzem odnowy - Pojawia się pop up z formularzem do wpisania nowej daty wygaśnięcia dokumentu.
	### Zdarzenia:
-  Przycisk “Zatwierdź”: Zmienia datę wygaśnięcia dokumentu,  zapisuję zmianę do bazy i zamyka pop-up
- Przycisk Anuluj: Zamyka pop-up.

## Edytowanie dokumentu - Wyświetla się formularz do wpisania zmian danych do dokumentu.
	### Zdarzenia: 
- Przycisk Anuluj: Zamyka ekran formularza i przekierowywuje do ekranu ze szczegółami dokumentu.
- Przycisk Zatwierdź: Zapisuje zmiany do bazy danych i przekierowywuje do ekranu ze szczegółami dokumentu.

# Podział Pracy:
## Łukasz Hebel:
- Implementacja bazy danych
- Stworzenie makiet projektu
- Stworzenie ekranu głównego i logiki z nią powiązaną
- Stworzenie ekranu i logiki do edytowania dokumentu
- Stworzenie repozytorium



## Kacper Kolator
- Struktura i model bazy danych
- Stworzenie ekranu z dodawaniem dokumentu
- Dokumentacja
- Stworzenie ekranu ze szczegółami dokumentu i ekranu do odnowienia

