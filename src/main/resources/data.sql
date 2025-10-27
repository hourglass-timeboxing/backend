INSERT INTO "user" (username) VALUES
('max.mustermann'),
('anna.schmidt'),
('tom.mueller'),
('lisa.weber'),
('peter.fischer');

INSERT INTO todo_item (name, notes, category, priority, status, deadline, progress, required_time, user_id) VALUES
('Projektdokumentation schreiben', 'Technische Dokumentation für das Hourglass-Projekt erstellen', 'WORK', 'HIGH', 'BACKLOG', '2025-11-03T14:33:52.028470', 0.0, 180, 1),
('Machine Learning Vorlesung vorbereiten', 'Folien 1-50 durcharbeiten und Übungsaufgaben lösen', 'UNIVERSITY', 'HIGH', 'TIMEBOXED', '2025-10-30T14:33:52.028470', 0.3, 120, 1),
('Lauftraining', '10km Lauf im Park', 'SPORTS', 'MEDIUM', 'BACKLOG', '2025-10-29T14:33:52.028470', 0.0, 60, 1),
('Steuerklärung vorbereiten', 'Belege sammeln und sortieren', 'PERSONAL', 'MEDIUM', 'BACKLOG', '2025-11-26T14:33:52.028470', 0.5, 90, 1),
('Code Review durchführen', 'Pull Requests von Teamkollegen reviewen', 'WORK', 'LOW', 'DONE', '2025-10-26T14:33:52.028470', 1.0, 45, 1);

INSERT INTO todo_item (name, notes, category, priority, status, deadline, progress, required_time, user_id) VALUES
('Bachelorarbeit schreiben', 'Kapitel 3: Implementierung', 'UNIVERSITY', 'HIGH', 'TIMEBOXED', '2025-11-10T14:33:52.028470', 0.6, 240, 2),
('Präsentation vorbereiten', 'Slides für Seminar erstellen', 'UNIVERSITY', 'HIGH', 'BACKLOG', '2025-11-01T14:33:52.028470', 0.2, 90, 2),
('Yoga-Kurs', 'Entspannungsübungen lernen', 'SPORTS', 'LOW', 'BACKLOG', '2025-10-31T14:33:52.028470', 0.0, 60, 2),
('Geburtstag planen', 'Location buchen und Gäste einladen', 'PERSONAL', 'MEDIUM', 'BACKLOG', '2025-11-16T14:33:52.028470', 0.4, 120, 2),
('Urlaubsfotos sortieren', 'Fotos vom Sommerurlaub organisieren', 'FREETIME', 'LOW', 'DONE', '2025-10-25T14:33:52.028470', 1.0, 60, 2);

INSERT INTO todo_item (name, notes, category, priority, status, deadline, progress, required_time, user_id) VALUES
('Bug Fix in Production', 'Critical bug in payment system', 'WORK', 'HIGH', 'TIMEBOXED', '2025-10-28T14:33:52.028470', 0.7, 180, 3),
('Sprint Planning Meeting', 'Vorbereitung für nächsten Sprint', 'WORK', 'MEDIUM', 'BACKLOG', '2025-10-30T14:33:52.028470', 0.0, 60, 3),
('Krafttraining', 'Gym Session - Oberkörper', 'SPORTS', 'MEDIUM', 'BACKLOG', '2025-10-28T14:33:52.028470', 0.0, 90, 3),
('Auto zur Inspektion bringen', 'Jährliche Wartung', 'PERSONAL', 'HIGH', 'BACKLOG', '2025-11-03T14:33:52.028470', 0.0, 120, 3),
('Docker Setup dokumentieren', 'README für neues Team-Mitglied', 'WORK', 'LOW', 'DONE', '2025-10-24T14:33:52.028470', 1.0, 30, 3);

INSERT INTO todo_item (name, notes, category, priority, status, deadline, progress, required_time, user_id) VALUES
('Masterarbeit Recherche', 'Literaturrecherche für Kapitel 2', 'UNIVERSITY', 'HIGH', 'TIMEBOXED', '2025-11-06T14:33:52.028470', 0.5, 300, 4),
('Statistik Hausaufgaben', 'Aufgaben 1-10 lösen', 'UNIVERSITY', 'MEDIUM', 'BACKLOG', '2025-11-01T14:33:52.028470', 0.3, 120, 4),
('Schwimmen gehen', 'Ausdauertraining im Schwimmbad', 'SPORTS', 'LOW', 'BACKLOG', '2025-10-29T14:33:52.028470', 0.0, 60, 4),
('Wohnung putzen', 'Großputz durchführen', 'PERSONAL', 'MEDIUM', 'BACKLOG', '2025-10-28T14:33:52.028470', 0.0, 90, 4),
('Konferenz-Paper einreichen', 'Final submission für ICML', 'UNIVERSITY', 'HIGH', 'DONE', '2025-10-22T14:33:52.028470', 1.0, 240, 4);

INSERT INTO todo_item (name, notes, category, priority, status, deadline, progress, required_time, user_id) VALUES
('Jahresabschluss vorbereiten', 'Finanzberichte zusammenstellen', 'WORK', 'HIGH', 'BACKLOG', '2025-11-11T14:33:52.028470', 0.2, 360, 5),
('Team Building Event organisieren', 'Location und Aktivitäten planen', 'WORK', 'MEDIUM', 'BACKLOG', '2025-11-26T14:33:52.028470', 0.1, 120, 5),
('Mountainbike Tour', '50km Trail durch den Schwarzwald', 'SPORTS', 'MEDIUM', 'BACKLOG', '2025-11-03T14:33:52.028470', 0.0, 180, 5),
('Renovierung Bad', 'Handwerker koordinieren', 'PERSONAL', 'HIGH', 'TIMEBOXED', '2025-11-06T14:33:52.028470', 0.6, 240, 5),
('Quartalsmeeting moderieren', 'Q4 Review präsentieren', 'WORK', 'MEDIUM', 'DONE', '2025-10-23T14:33:52.028470', 1.0, 120, 5);

INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Team Meeting', 'Wöchentliches Standup-Meeting mit dem Entwicklerteam', '2025-10-28T10:00:00', '2025-10-28T11:00:00', 'Konferenzraum A', 4285990132, 'WORK', 1),
('Fitnessstudio', 'Krafttraining und Cardio', '2025-10-30T16:00:00', '2025-10-30T18:30:00', 'FitX Studio', 4289801013, 'SPORTS', 1),
('Zahnarzttermin', 'Routine-Untersuchung', '2025-11-02T14:30:00', '2025-11-02T15:30:00', 'Dr. Müller, Hauptstraße 42', 4283782227, 'PERSONAL', 1),
('Projektpräsentation', 'Quartalsergebnisse vorstellen', '2025-11-04T09:00:00', '2025-11-04T11:00:00', 'Hauptbüro', 4294198273, 'WORK', 1),
('Spieleabend', 'Gesellschaftsspiele mit Freunden', '2025-11-03T19:00:00', '2025-11-03T23:00:00', 'Zuhause', 4294934528, 'FREETIME', 1),
('Morgen Standup', 'Daily Scrum Meeting', '2025-10-28T09:00:00', '2025-10-28T09:20:00', 'Office', 4285990132, 'WORK', 1),
('Mittagspause', 'Lunch Break', '2025-10-28T12:00:00', '2025-10-28T13:00:00', 'Kantine', 4294934528, 'FREETIME', 1),
('Kaffee mit Kollegen', 'Coffee Break', '2025-10-30T15:00:00', '2025-10-30T15:30:00', 'Büroküche', 4294934528, 'FREETIME', 1),
('Arzttermin', 'Kontrolluntersuchung', '2025-10-31T11:30:00', '2025-10-31T12:30:00', 'Dr. Weber, Bahnhofstraße 15', 4283782227, 'PERSONAL', 1),
('Abendessen Freunde', 'Dinner with friends', '2025-10-31T19:00:00', '2025-10-31T21:00:00', 'Restaurant Bella Italia', 4294934528, 'FREETIME', 1);

INSERT INTO fixed_event (id, repeat_schedule) VALUES
(1, 'ONCE'),
(2, 'ONCE'),
(3, 'ONCE'),
(4, 'ONCE'),
(5, 'ONCE'),
(6, 'ONCE'),
(7, 'ONCE'),
(8, 'ONCE'),
(9, 'ONCE'),
(10, 'ONCE');

INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Algorithmen Vorlesung', 'Vorlesung: Graphenalgorithmen', '2025-10-29T08:15:00', '2025-10-29T09:45:00', 'Hörsaal 101', 4294945284, 'UNIVERSITY', 2),
('Geburtstagsfeier', 'Peters 30. Geburtstag', '2025-11-06T19:00:00', '2025-11-06T23:00:00', 'Restaurant Adria', 4294951680, 'FREETIME', 2),
('Lerngruppe', 'Machine Learning Übungen besprechen', '2025-10-30T14:00:00', '2025-10-30T17:00:00', 'Bibliothek', 4278255360, 'UNIVERSITY', 2),
('Yoga Kurs', 'Hatha Yoga für Anfänger', '2025-10-28T18:30:00', '2025-10-28T19:30:00', 'Yoga Studio Zen', 4283215360, 'SPORTS', 2),
('Kinoabend', 'Neuer Marvel Film', '2025-10-31T20:00:00', '2025-10-31T23:00:00', 'CineStar', 4289331200, 'FREETIME', 2);

INSERT INTO fixed_event (id, repeat_schedule) VALUES
(11, 'WEEK'),
(12, 'YEAR'),
(13, 'WEEK'),
(14, 'WEEK'),
(15, 'MONTH');

INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Daily Standup', 'Tägliches Scrum Meeting', '2025-10-28T09:00:00', '2025-10-28T09:15:00', 'Online - Zoom', 4285990132, 'WORK', 3),
('Gym Session', 'Ganzkörpertraining', '2025-10-28T17:00:00', '2025-10-28T18:30:00', 'McFit', 4289801013, 'SPORTS', 3),
('Client Meeting', 'Projektstatus besprechen', '2025-10-30T14:00:00', '2025-10-30T16:00:00', 'Kundenbüro', 4285990132, 'WORK', 3),
('Grillen mit Freunden', 'BBQ im Garten', '2025-11-03T17:00:00', '2025-11-03T22:00:00', 'Bei Mike', 4294934528, 'FREETIME', 3),
('Autowerkstatt', 'Inspektion und Ölwechsel', '2025-11-04T10:00:00', '2025-11-04T11:00:00', 'Auto Meier', 4283782227, 'PERSONAL', 3);

INSERT INTO fixed_event (id, repeat_schedule) VALUES
(16, 'DAY'),
(17, 'WEEK'),
(18, 'WEEK'),
(19, 'MONTH'),
(20, 'YEAR');

INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Doktorandenseminar', 'Präsentation aktueller Forschungsergebnisse', '2025-11-02T10:00:00', '2025-11-02T12:00:00', 'Seminarraum 203', 4294945284, 'UNIVERSITY', 4),
('Schwimmtraining', 'Kraul-Technik verbessern', '2025-10-29T07:00:00', '2025-10-29T08:00:00', 'Stadtbad', 4278255360, 'SPORTS', 4),
('Supervision Termin', 'Besprechung Masterarbeit mit Prof. Schmidt', '2025-11-05T13:00:00', '2025-11-05T14:00:00', 'Büro Prof. Schmidt', 4294945284, 'UNIVERSITY', 4),
('Mietvertrag unterschreiben', 'Neue Wohnung besichtigen', '2025-10-31T15:00:00', '2025-10-31T16:00:00', 'Immobilienbüro', 4283782227, 'PERSONAL', 4),
('Buchclub', 'Diskussion über aktuelles Buch', '2025-11-08T19:00:00', '2025-11-08T21:00:00', 'Café Literatur', 4294934528, 'FREETIME', 4);

INSERT INTO fixed_event (id, repeat_schedule) VALUES
(21, 'WEEK'),
(22, 'WEEK'),
(23, 'MONTH'),
(24, 'MONTH'),
(25, 'MONTH');

INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Vorstandssitzung', 'Monatliche Strategiebesprechung', '2025-11-02T10:00:00', '2025-11-02T12:00:00', 'Boardroom', 4285990132, 'WORK', 5),
('Mountain Bike Tour', 'Wöchentliche Ausfahrt mit dem Bike-Club', '2025-10-30T09:00:00', '2025-10-30T12:00:00', 'Schwarzwald Trails', 4283215360, 'SPORTS', 5),
('Baumarkt', 'Materialien für Badezimmer-Renovierung kaufen', '2025-10-29T10:00:00', '2025-10-29T12:00:00', 'Bauhaus', 4283782227, 'PERSONAL', 5),
('Kundenpräsentation', 'Neue Produktlinie vorstellen', '2025-11-07T14:00:00', '2025-11-07T16:00:00', 'Kunde AG', 4285990132, 'WORK', 5),
('Weinprobe', 'Italienischer Rotwein', '2025-11-11T18:00:00', '2025-11-11T21:00:00', 'Vinothek', 4294934528, 'FREETIME', 5);

INSERT INTO fixed_event (id, repeat_schedule) VALUES
(26, 'MONTH'),
(27, 'WEEK'),
(28, 'MONTH'),
(29, 'MONTH'),
(30, 'MONTH');

INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Timebox: ML Vorlesung', 'Scheduled time for ML Vorlesung vorbereiten', '2025-10-29T14:00:00', '2025-10-29T16:00:00', 'Home Office', 4278190335, 'UNIVERSITY', 1),
('Timebox: Lauftraining', 'Scheduled time for Lauftraining', '2025-10-28T08:00:00', '2025-10-28T09:00:00', 'Park', 4283782227, 'SPORTS', 1),
('Timebox: Projektdokumentation', 'Scheduled time for Projektdokumentation schreiben', '2025-10-29T16:30:00', '2025-10-29T18:00:00', 'Home Office', 4285990132, 'WORK', 1),
('Timebox: Code Review', 'Scheduled time for Code Review durchführen', '2025-10-30T09:00:00', '2025-10-30T10:00:00', 'Office', 4285990132, 'WORK', 1),
('Timebox: Steuerklärung', 'Scheduled time for Steuerklärung vorbereiten', '2025-10-30T19:00:00', '2025-10-30T20:30:00', 'Home', 4283782227, 'PERSONAL', 1),
('Timebox: ML Vorlesung Teil 2', 'Scheduled time for ML Vorlesung continued', '2025-10-31T10:00:00', '2025-10-31T11:30:00', 'Home Office', 4278190335, 'UNIVERSITY', 1),
('Timebox: Projektdokumentation Teil 2', 'Scheduled time for Projektdokumentation continued', '2025-10-31T15:00:00', '2025-10-31T17:00:00', 'Home Office', 4285990132, 'WORK', 1);

INSERT INTO timebox (id, todo_id) VALUES
(31, 2),
(32, 3),
(33, 1),
(34, 5),
(35, 4),
(36, 2),
(37, 1);

INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Timebox: Bachelorarbeit', 'Scheduled time for Bachelorarbeit', '2025-10-30T10:00:00', '2025-10-30T14:00:00', 'Library', 4294945284, 'UNIVERSITY', 2),
('Timebox: Yoga', 'Scheduled time for Yoga-Kurs', '2025-10-28T18:00:00', '2025-10-28T19:00:00', 'Yoga Studio', 4283215360, 'SPORTS', 2);

INSERT INTO timebox (id, todo_id) VALUES
(38, 6),
(39, 8);

INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Timebox: Bug Fix', 'Scheduled time for Bug Fix', '2025-10-28T09:00:00', '2025-10-28T12:00:00', 'Office', 4289801013, 'WORK', 3),
('Timebox: Krafttraining', 'Scheduled time for Krafttraining', '2025-10-29T17:00:00', '2025-10-29T18:30:00', 'Gym', 4283782227, 'SPORTS', 3);

INSERT INTO timebox (id, todo_id) VALUES
(40, 11),
(41, 13);