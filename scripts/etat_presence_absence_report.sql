-- 03/11/2022

INSERT INTO REPORT(name, description,status,category, create_date, mod_date, mod_by) VALUES ('presenceEtudiant','Présence d\'un Etudiant',1,'Présence et Absence',now(),now(),1);
INSERT INTO REPORT(name, description,status,category, create_date, mod_date, mod_by) VALUES ('ListePresenceStudents','Présence des Etudiants',1,'Présence et Absence',now(),now(),1);
INSERT INTO REPORT(name, description,status,category, create_date, mod_date, mod_by) VALUES ('absenceStudent','Absence d\'un Etudiant',1,'Présence et Absence',now(),now(),1);
INSERT INTO REPORT(name, description,status,category, create_date, mod_date, mod_by) VALUES ('ListeAbsenceStudents','Absence des Etudiants',1,'Présence et Absence',now(),now(),1);

INSERT INTO REPORT(name, description,status,category, create_date, mod_date, mod_by) VALUES ('presenceEnseignant','Présence d\'un Enseignant',1,'Présence et Absence',now(),now(),1);
INSERT INTO REPORT(name, description,status,category, create_date, mod_date, mod_by) VALUES ('ListePresenceEnseignants','Présence des Enseignants',1,'Présence et Absence',now(),now(),1);
INSERT INTO REPORT(name, description,status,category, create_date, mod_date, mod_by) VALUES ('absenceEnseignant','Absence d\'un Enseignant',1,'Présence et Absence',now(),now(),1);
INSERT INTO REPORT(name, description,status,category, create_date, mod_date, mod_by) VALUES ('ListeAbsenceEnseignants','Absence des Enseignants',1,'Présence et Absence',now(),now(),1);



INSERT INTO PARAMETER(name,data_type,create_date,mod_date,mod_by,display_name,input_type,parameter_sql) values('levelId','Long',now(),now(),1,'Niveau','List','SELECT LEVEL_ID, NAME FROM LEVELS');