INSERT INTO users (username,email,fullname,password_hash,role)
VALUES
    ('Whyte','fermentum.vel@icloud.edu','Jocelyn Whitfield','$2a$12$u.QpNOA2iGgeNsmrYI2gXeZUCu8SI.apgNi.auN3NNKiqQyXueURa','user'),
    ('SBillCanine','auctor.vitae@aol.couk','Sybill Cain','$2a$12$u.QpNOA2iGgeNsmrYI2gXeZUCu8SI.apgNi.auN3NNKiqQyXueURa','user'),
    ('DrAlemond','tristique.senectus.et@hotmail.com','Dale Raymond','$2a$12$u.QpNOA2iGgeNsmrYI2gXeZUCu8SI.apgNi.auN3NNKiqQyXueURa','admin'),
    ('HJFod','ante.ipsum@hotmail.couk','Hamish Bradford','$2a$12$u.QpNOA2iGgeNsmrYI2gXeZUCu8SI.apgNi.auN3NNKiqQyXueURa','admin'),
    ('Xandra6967','malesuada.fames.ac@google.ca','Xandra Adkins','$2a$12$u.QpNOA2iGgeNsmrYI2gXeZUCu8SI.apgNi.auN3NNKiqQyXueURa','user');
    ('Phainon','phainon@gmail.com','Phainon Khaslana','$2a$12$u.QpNOA2iGgeNsmrYI2gXeZUCu8SI.apgNi.auN3NNKiqQyXueURa','user'),
    ('Cherry','cerydra@gmail.com','Cerydra Amphoreus','$2a$12$u.QpNOA2iGgeNsmrYI2gXeZUCu8SI.apgNi.auN3NNKiqQyXueURa','user'),
    ('Kirito','kirito.kirigaya@gmail.com','Kirito Kirigaya','$2a$12$u.QpNOA2iGgeNsmrYI2gXeZUCu8SI.apgNi.auN3NNKiqQyXueURa','user'),
    ('Asuna','asuna.yuuki@gmail.com','Asuna Yuuki','$2a$12$u.QpNOA2iGgeNsmrYI2gXeZUCu8SI.apgNi.auN3NNKiqQyXueURa','user'),
    ('Murban','murban@gmail.com','Murban Murban','$2a$12$u.QpNOA2iGgeNsmrYI2gXeZUCu8SI.apgNi.auN3NNKiqQyXueURa','admin');
    --Password: password123
    --Encryption BCrypt 12 rounds

INSERT INTO tags (name)
VALUES
    ('Politics'),
    ('Lifestyle'),
    ('Entertainment'),
    ('Finance'),
    ('Gaming'),
    ('Anime'),
    ('Art'),
    ('Sports'),
    ('Environmental'),
    ('History');

INSERT INTO pictures (owner_id,description)
VALUES
    ('1','Cakar'),
    ('2','Alan Turing'),
    ('2','Bocchi The Rock'),
    ('3','KOKOP??'),
    ('3','5 RIBU?????'),
    ('3','Kata Ilham PBW nya 100'),
    ('4','Space X'),
    ('4','WHEN YH?'),
    ('4','Tutor Terbang'),
    ('4','kerasukan HI-RES');

INSERT INTO tagging (picture_id,tag_id)
VALUES
    ('1','2'),
    ('2','10'),
    ('2','1'),
    ('3','6'),
    ('3','7'),
    ('3','3'),
    ('4','1'),
    ('4','3'),
    ('4','4'),
    ('4','9'),
    ('5','1'),
    ('5','3'),
    ('5','4'),
    ('5','5'),
    ('5','10'),
    ('6','3'),
    ('6','5'),
    ('6','6'),
    ('6','8'),
    ('6','2'),
    ('6','10');