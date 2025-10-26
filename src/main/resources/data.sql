-- Insert test data for users
-- Note: No need to clear data or reset sequences since ddl-auto=create-drop recreates tables on each restart
INSERT INTO "user" (username) VALUES
('max.mustermann'),
('anna.schmidt'),
('tom.mueller'),
('lisa.weber'),
('peter.fischer');

-- Insert test data for todo_items (5 for each user = 25 total)
-- User 1: max.mustermann
INSERT INTO todo_item (name, notes, category, priority, status, deadline, progress, required_time, user_id) VALUES
('Projektdokumentation schreiben', 'Technische Dokumentation für das Hourglass-Projekt erstellen', 'WORK', 'HIGH', 'BACKLOG', NOW() + INTERVAL '7 days', 0.0, 180, 1),
('Machine Learning Vorlesung vorbereiten', 'Folien 1-50 durcharbeiten und Übungsaufgaben lösen', 'UNIVERSITY', 'HIGH', 'TIMEBOXED', NOW() + INTERVAL '3 days', 0.3, 120, 1),
('Lauftraining', '10km Lauf im Park', 'SPORTS', 'MEDIUM', 'BACKLOG', NOW() + INTERVAL '2 days', 0.0, 60, 1),
('Steuerklärung vorbereiten', 'Belege sammeln und sortieren', 'PERSONAL', 'MEDIUM', 'BACKLOG', NOW() + INTERVAL '30 days', 0.5, 90, 1),
('Code Review durchführen', 'Pull Requests von Teamkollegen reviewen', 'WORK', 'LOW', 'DONE', NOW() - INTERVAL '1 day', 1.0, 45, 1);

-- User 2: anna.schmidt
INSERT INTO todo_item (name, notes, category, priority, status, deadline, progress, required_time, user_id) VALUES
('Bachelorarbeit schreiben', 'Kapitel 3: Implementierung', 'UNIVERSITY', 'HIGH', 'TIMEBOXED', NOW() + INTERVAL '14 days', 0.6, 240, 2),
('Präsentation vorbereiten', 'Slides für Seminar erstellen', 'UNIVERSITY', 'HIGH', 'BACKLOG', NOW() + INTERVAL '5 days', 0.2, 90, 2),
('Yoga-Kurs', 'Entspannungsübungen lernen', 'SPORTS', 'LOW', 'BACKLOG', NOW() + INTERVAL '4 days', 0.0, 60, 2),
('Geburtstag planen', 'Location buchen und Gäste einladen', 'PERSONAL', 'MEDIUM', 'BACKLOG', NOW() + INTERVAL '20 days', 0.4, 120, 2),
('Urlaubsfotos sortieren', 'Fotos vom Sommerurlaub organisieren', 'FREETIME', 'LOW', 'DONE', NOW() - INTERVAL '2 days', 1.0, 60, 2);

-- User 3: tom.mueller
INSERT INTO todo_item (name, notes, category, priority, status, deadline, progress, required_time, user_id) VALUES
('Bug Fix in Production', 'Critical bug in payment system', 'WORK', 'HIGH', 'TIMEBOXED', NOW() + INTERVAL '1 day', 0.7, 180, 3),
('Sprint Planning Meeting', 'Vorbereitung für nächsten Sprint', 'WORK', 'MEDIUM', 'BACKLOG', NOW() + INTERVAL '3 days', 0.0, 60, 3),
('Krafttraining', 'Gym Session - Oberkörper', 'SPORTS', 'MEDIUM', 'BACKLOG', NOW() + INTERVAL '1 day', 0.0, 90, 3),
('Auto zur Inspektion bringen', 'Jährliche Wartung', 'PERSONAL', 'HIGH', 'BACKLOG', NOW() + INTERVAL '7 days', 0.0, 120, 3),
('Docker Setup dokumentieren', 'README für neues Team-Mitglied', 'WORK', 'LOW', 'DONE', NOW() - INTERVAL '3 days', 1.0, 30, 3);

-- User 4: lisa.weber
INSERT INTO todo_item (name, notes, category, priority, status, deadline, progress, required_time, user_id) VALUES
('Masterarbeit Recherche', 'Literaturrecherche für Kapitel 2', 'UNIVERSITY', 'HIGH', 'TIMEBOXED', NOW() + INTERVAL '10 days', 0.5, 300, 4),
('Statistik Hausaufgaben', 'Aufgaben 1-10 lösen', 'UNIVERSITY', 'MEDIUM', 'BACKLOG', NOW() + INTERVAL '5 days', 0.3, 120, 4),
('Schwimmen gehen', 'Ausdauertraining im Schwimmbad', 'SPORTS', 'LOW', 'BACKLOG', NOW() + INTERVAL '2 days', 0.0, 60, 4),
('Wohnung putzen', 'Großputz durchführen', 'PERSONAL', 'MEDIUM', 'BACKLOG', NOW() + INTERVAL '1 day', 0.0, 90, 4),
('Konferenz-Paper einreichen', 'Final submission für ICML', 'UNIVERSITY', 'HIGH', 'DONE', NOW() - INTERVAL '5 days', 1.0, 240, 4);

-- User 5: peter.fischer
INSERT INTO todo_item (name, notes, category, priority, status, deadline, progress, required_time, user_id) VALUES
('Jahresabschluss vorbereiten', 'Finanzberichte zusammenstellen', 'WORK', 'HIGH', 'BACKLOG', NOW() + INTERVAL '15 days', 0.2, 360, 5),
('Team Building Event organisieren', 'Location und Aktivitäten planen', 'WORK', 'MEDIUM', 'BACKLOG', NOW() + INTERVAL '30 days', 0.1, 120, 5),
('Mountainbike Tour', '50km Trail durch den Schwarzwald', 'SPORTS', 'MEDIUM', 'BACKLOG', NOW() + INTERVAL '7 days', 0.0, 180, 5),
('Renovierung Bad', 'Handwerker koordinieren', 'PERSONAL', 'HIGH', 'TIMEBOXED', NOW() + INTERVAL '10 days', 0.6, 240, 5),
('Quartalsmeeting moderieren', 'Q4 Review präsentieren', 'WORK', 'MEDIUM', 'DONE', NOW() - INTERVAL '4 days', 1.0, 120, 5);

-- Insert test data for events and fixed_events (20% of daily time: 8am-10pm for user 1)
-- User 1: max.mustermann
INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Team Meeting', 'Wöchentliches Standup-Meeting mit dem Entwicklerteam', NOW() + INTERVAL '1 day 10 hours', NOW() + INTERVAL '1 day 11 hours', 'Konferenzraum A', 4285990132, 'WORK', 1),
('Fitnessstudio', 'Krafttraining und Cardio', NOW() + INTERVAL '2 days 16 hours', NOW() + INTERVAL '2 days 18 hours 30 minutes', 'FitX Studio', 4289801013, 'SPORTS', 1),
('Zahnarzttermin', 'Routine-Untersuchung', NOW() + INTERVAL '5 days 14 hours 30 minutes', NOW() + INTERVAL '5 days 15 hours 30 minutes', 'Dr. Müller, Hauptstraße 42', 4283782227, 'PERSONAL', 1),
('Projektpräsentation', 'Quartalsergebnisse vorstellen', NOW() + INTERVAL '8 days 9 hours', NOW() + INTERVAL '8 days 11 hours', 'Hauptbüro', 4294198273, 'WORK', 1),
('Spieleabend', 'Gesellschaftsspiele mit Freunden', NOW() + INTERVAL '6 days 19 hours', NOW() + INTERVAL '6 days 23 hours', 'Zuhause', 4294934528, 'FREETIME', 1),
('Morgen Standup', 'Daily Scrum Meeting', NOW() + INTERVAL '1 day 9 hours', NOW() + INTERVAL '1 day 9 hours 15 minutes', 'Office', 4285990132, 'WORK', 1),
('Mittagspause', 'Lunch Break', NOW() + INTERVAL '1 day 12 hours', NOW() + INTERVAL '1 day 13 hours', 'Kantine', 4294934528, 'FREETIME', 1),
('Kaffee mit Kollegen', 'Coffee Break', NOW() + INTERVAL '2 day 15 hours', NOW() + INTERVAL '2 day 15 hours 30 minutes', 'Büroküche', 4294934528, 'FREETIME', 1),
('Arzttermin', 'Kontrolluntersuchung', NOW() + INTERVAL '3 day 11 hours 30 minutes', NOW() + INTERVAL '3 day 12 hours 30 minutes', 'Dr. Weber, Bahnhofstraße 15', 4283782227, 'PERSONAL', 1),
('Abendessen Freunde', 'Dinner with friends', NOW() + INTERVAL '3 day 19 hours', NOW() + INTERVAL '3 day 21 hours', 'Restaurant Bella Italia', 4294934528, 'FREETIME', 1);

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

-- User 2: anna.schmidt
INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Algorithmen Vorlesung', 'Vorlesung: Graphenalgorithmen', NOW() + INTERVAL '2 days 8 hours 15 minutes', NOW() + INTERVAL '2 days 9 hours 45 minutes', 'Hörsaal 101', 4294945284, 'UNIVERSITY', 2),
('Geburtstagsfeier', 'Peters 30. Geburtstag', NOW() + INTERVAL '10 days 19 hours', NOW() + INTERVAL '10 days 23 hours', 'Restaurant Adria', 4294951680, 'FREETIME', 2),
('Lerngruppe', 'Machine Learning Übungen besprechen', NOW() + INTERVAL '3 days 14 hours', NOW() + INTERVAL '3 days 17 hours', 'Bibliothek', 4278255360, 'UNIVERSITY', 2),
('Yoga Kurs', 'Hatha Yoga für Anfänger', NOW() + INTERVAL '1 day 18 hours 30 minutes', NOW() + INTERVAL '1 day 19 hours 30 minutes', 'Yoga Studio Zen', 4283215360, 'SPORTS', 2),
('Kinoabend', 'Neuer Marvel Film', NOW() + INTERVAL '4 days 20 hours', NOW() + INTERVAL '4 days 23 hours', 'CineStar', 4289331200, 'FREETIME', 2);

INSERT INTO fixed_event (id, repeat_schedule) VALUES
(11, 'WEEK'),
(12, 'YEAR'),
(13, 'WEEK'),
(14, 'WEEK'),
(15, 'MONTH');

-- User 3: tom.mueller
INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Daily Standup', 'Tägliches Scrum Meeting', NOW() + INTERVAL '1 day 9 hours', NOW() + INTERVAL '1 day 9 hours 15 minutes', 'Online - Zoom', 4285990132, 'WORK', 3),
('Gym Session', 'Ganzkörpertraining', NOW() + INTERVAL '1 day 17 hours', NOW() + INTERVAL '1 day 18 hours 30 minutes', 'McFit', 4289801013, 'SPORTS', 3),
('Client Meeting', 'Projektstatus besprechen', NOW() + INTERVAL '3 days 14 hours', NOW() + INTERVAL '3 days 16 hours', 'Kundenbüro', 4285990132, 'WORK', 3),
('Grillen mit Freunden', 'BBQ im Garten', NOW() + INTERVAL '7 days 17 hours', NOW() + INTERVAL '7 days 22 hours', 'Bei Mike', 4294934528, 'FREETIME', 3),
('Autowerkstatt', 'Inspektion und Ölwechsel', NOW() + INTERVAL '8 days 10 hours', NOW() + INTERVAL '8 days 11 hours', 'Auto Meier', 4283782227, 'PERSONAL', 3);

INSERT INTO fixed_event (id, repeat_schedule) VALUES
(16, 'DAY'),
(17, 'WEEK'),
(18, 'WEEK'),
(19, 'MONTH'),
(20, 'YEAR');

-- User 4: lisa.weber
INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Doktorandenseminar', 'Präsentation aktueller Forschungsergebnisse', NOW() + INTERVAL '5 days 10 hours', NOW() + INTERVAL '5 days 12 hours', 'Seminarraum 203', 4294945284, 'UNIVERSITY', 4),
('Schwimmtraining', 'Kraul-Technik verbessern', NOW() + INTERVAL '2 days 7 hours', NOW() + INTERVAL '2 days 8 hours', 'Stadtbad', 4278255360, 'SPORTS', 4),
('Supervision Termin', 'Besprechung Masterarbeit mit Prof. Schmidt', NOW() + INTERVAL '9 days 13 hours', NOW() + INTERVAL '9 days 14 hours', 'Büro Prof. Schmidt', 4294945284, 'UNIVERSITY', 4),
('Mietvertrag unterschreiben', 'Neue Wohnung besichtigen', NOW() + INTERVAL '4 days 15 hours', NOW() + INTERVAL '4 days 16 hours', 'Immobilienbüro', 4283782227, 'PERSONAL', 4),
('Buchclub', 'Diskussion über aktuelles Buch', NOW() + INTERVAL '12 days 19 hours', NOW() + INTERVAL '12 days 21 hours', 'Café Literatur', 4294934528, 'FREETIME', 4);

INSERT INTO fixed_event (id, repeat_schedule) VALUES
(21, 'WEEK'),
(22, 'WEEK'),
(23, 'MONTH'),
(24, 'MONTH'),
(25, 'MONTH');

-- User 5: peter.fischer
INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Vorstandssitzung', 'Monatliche Strategiebesprechung', NOW() + INTERVAL '6 days 10 hours', NOW() + INTERVAL '6 days 12 hours', 'Boardroom', 4285990132, 'WORK', 5),
('Mountain Bike Tour', 'Wöchentliche Ausfahrt mit dem Bike-Club', NOW() + INTERVAL '3 days 9 hours', NOW() + INTERVAL '3 days 12 hours', 'Schwarzwald Trails', 4283215360, 'SPORTS', 5),
('Baumarkt', 'Materialien für Badezimmer-Renovierung kaufen', NOW() + INTERVAL '2 days 10 hours', NOW() + INTERVAL '2 days 12 hours', 'Bauhaus', 4283782227, 'PERSONAL', 5),
('Kundenpräsentation', 'Neue Produktlinie vorstellen', NOW() + INTERVAL '11 days 14 hours', NOW() + INTERVAL '11 days 16 hours', 'Kunde AG', 4285990132, 'WORK', 5),
('Weinprobe', 'Italienischer Rotwein', NOW() + INTERVAL '15 days 18 hours', NOW() + INTERVAL '15 days 21 hours', 'Vinothek', 4294934528, 'FREETIME', 5);

INSERT INTO fixed_event (id, repeat_schedule) VALUES
(26, 'MONTH'),
(27, 'WEEK'),
(28, 'MONTH'),
(29, 'MONTH'),
(30, 'MONTH');

-- Insert test data for timeboxes (Timebox is an Event type that links to TodoItems)
-- Timebox inherits from Event, so we insert into event table first, then timebox table

-- User 1 Timeboxes (30% of daily time: 8am-10pm)
INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Timebox: ML Vorlesung', 'Scheduled time for ML Vorlesung vorbereiten', NOW() + INTERVAL '1 day 14 hours', NOW() + INTERVAL '1 day 16 hours', 'Home Office', 4278190335, 'UNIVERSITY', 1),
('Timebox: Lauftraining', 'Scheduled time for Lauftraining', NOW() + INTERVAL '1 day 8 hours', NOW() + INTERVAL '1 day 9 hours', 'Park', 4283782227, 'SPORTS', 1),
('Timebox: Projektdokumentation', 'Scheduled time for Projektdokumentation schreiben', NOW() + INTERVAL '1 day 16 hours 30 minutes', NOW() + INTERVAL '1 day 18 hours', 'Home Office', 4285990132, 'WORK', 1),
('Timebox: Code Review', 'Scheduled time for Code Review durchführen', NOW() + INTERVAL '2 day 9 hours', NOW() + INTERVAL '2 day 10 hours', 'Office', 4285990132, 'WORK', 1),
('Timebox: Steuerklärung', 'Scheduled time for Steuerklärung vorbereiten', NOW() + INTERVAL '2 day 19 hours', NOW() + INTERVAL '2 day 20 hours 30 minutes', 'Home', 4283782227, 'PERSONAL', 1),
('Timebox: ML Vorlesung Teil 2', 'Scheduled time for ML Vorlesung continued', NOW() + INTERVAL '3 day 10 hours', NOW() + INTERVAL '3 day 11 hours 30 minutes', 'Home Office', 4278190335, 'UNIVERSITY', 1),
('Timebox: Projektdokumentation Teil 2', 'Scheduled time for Projektdokumentation continued', NOW() + INTERVAL '3 day 15 hours', NOW() + INTERVAL '3 day 17 hours', 'Home Office', 4285990132, 'WORK', 1);

INSERT INTO timebox (id, todo_id) VALUES
(31, 2),  -- ML Vorlesung timebox
(32, 3),  -- Lauftraining timebox
(33, 1),  -- Projektdokumentation timebox
(34, 5),  -- Code Review timebox
(35, 4),  -- Steuerklärung timebox
(36, 2),  -- ML Vorlesung Teil 2 timebox
(37, 1);  -- Projektdokumentation Teil 2 timebox

-- User 2 Timeboxes
INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Timebox: Bachelorarbeit', 'Scheduled time for Bachelorarbeit', NOW() + INTERVAL '3 days 10 hours', NOW() + INTERVAL '3 days 14 hours', 'Library', 4294945284, 'UNIVERSITY', 2),
('Timebox: Yoga', 'Scheduled time for Yoga-Kurs', NOW() + INTERVAL '1 day 18 hours', NOW() + INTERVAL '1 day 19 hours', 'Yoga Studio', 4283215360, 'SPORTS', 2);

INSERT INTO timebox (id, todo_id) VALUES
(38, 6),  -- Bachelorarbeit timebox
(39, 8);  -- Yoga timebox

-- User 3 Timeboxes
INSERT INTO event (name, description, start_date_time, end_date_time, location, color, category, user_id) VALUES
('Timebox: Bug Fix', 'Scheduled time for Bug Fix', NOW() + INTERVAL '1 day 9 hours', NOW() + INTERVAL '1 day 12 hours', 'Office', 4289801013, 'WORK', 3),
('Timebox: Krafttraining', 'Scheduled time for Krafttraining', NOW() + INTERVAL '2 days 17 hours', NOW() + INTERVAL '2 days 18 hours 30 minutes', 'Gym', 4283782227, 'SPORTS', 3);

INSERT INTO timebox (id, todo_id) VALUES
(40, 11), -- Bug Fix timebox
(41, 13); -- Krafttraining timebox
