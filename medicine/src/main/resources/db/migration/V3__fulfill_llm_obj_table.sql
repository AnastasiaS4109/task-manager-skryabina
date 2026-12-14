
create table taskmanager.llm_obj (id int, words_for_query text, sentence text);
create table taskmanager.discussion_llm (parent_id int, id int, child_id int);

insert into taskmanager.llm_obj (id, words_for_query, sentence) values (1, '','Как Вы оцените компенентность врача?' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (2, 'компетентный|энергичный|любит<->свою<->работу', 'Компетентный, энергичный специалист, врач любит свою работу');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (3, 'впечатление|отсутствие|конкретика|неопределенность|неуверенность|недостаточность|опыта', 'Впечатнение отсутствия конкретики,неопределенность,недостаточность опыта, ' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (4, 'впечатление|поверхностность|поверхностный', 'Поверхностный' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (5, 'врач|не|произвел|впечатление|стандартный|процесс|обращение', 'Врач не произвел особого впечатления, стандартный процесс обращения');

insert into taskmanager.llm_obj (id, words_for_query, sentence) values (6, '', 'Что повлияло на Ваше суждение?' );

insert into taskmanager.llm_obj (id, words_for_query, sentence) values (7, 'профессионально|последовательно|симптомы|история|болезнь|спрашивал|понял|суть|причины', 'Профессионально и последовательно спрашивал о симптомах и истории болезни, понял суть и ее причины' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (8, 'граммотные|обстоятельные|комментарии', 'Граммотные и обстоятельные комментарии');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (9, 'провел|внимательный|осмотр', 'Провел внимательный осмотр');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (10, 'выписал|качественные|недорогие|препараты', 'Выписал качественные и недорогие препараты');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (11, 'профессиональный|эпикриз', 'Профессиональный эпикриз');

insert into taskmanager.llm_obj (id, words_for_query, sentence) values (11, 'спрашивал|поверхностно|не|искал|действительные|причины', 'Спрашивал поверхностно, не искал действительные причины' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (12, 'Отсутствие|дельных|комментариев|признаки|профессионализм', 'Отсутствие дельных комментариев и признаков профессионализма');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (13, 'шаблонность|в|проведение|осмотр', 'Шаблонность в проведении осмотра');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (14, 'выписал|догогие|лекарства', 'Выписал дорогие лекарства');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (15, 'сомнительный|эпикриз|по|шаблону', 'Сомнительный эпикриз по шаблону');

insert into taskmanager.llm_obj (id, words_for_query, sentence) values (16, 'пустые|формальные|неосновательные|вопросы|не|по|делу|без|интереса|к|сути|исток|болезнь', 'Пустые, формальные, неосновательные вопросы, вопросы не по делу, без интереса к сути и истоку болезни' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (17, 'не|вел|разговор', 'Не вел разговор');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (18, 'формальный|неполный|небрежный|осмотр', 'Формальный, неполный и весьма небрежный осмотр');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (19, 'выписал|стандартные|лекарства', 'Выписал стандартные лекарства');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (20, 'сомнительный|бюрократический|эпикриз|по|шаблону', 'Сомнительный, бюрократический эпикриз по шаблону');


insert into taskmanager.llm_obj (id, words_for_query, sentence) values (21, '', 'Препараты Российские или импортные?' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (22, 'российский', 'российские' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (23, 'импортный', 'импортные' );

insert into taskmanager.llm_obj (id, words_for_query, sentence) values (24, '', 'Употреблял ли врач профессиональную лексику?' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (25, 'употреблял|доступно|пояснял', 'Употреблял, доступно пояснял' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (26, 'мало|употреблял|говорил|на|обывателький|язык', 'Мало употреблял, говорил на обывательском языке' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (27, 'употреблял|неуместно|для|проформы', 'Употреблял неуместно для проформы');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (28, '|не|употреблял|общался|как|профессионал|понятно|ясно', 'Не употреблял, но общался как профессионал - понятно и ясно');

insert into taskmanager.llm_obj (id, words_for_query, sentence) values (29, '', 'Как Вы оцените внимательность/участливость врача?' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (30, 'внимательный|участливый|позитивный|доброжелательный', 'Врач весьма внимательный, позитивный, доброжелательный' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (31, 'безразличен|нейтрален|невнимателен|к|самочувствие|пациент', 'Врач безразличен, невнимателен, нейтрален к самочувствию пациента' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (32, 'резок|грубоват|исходит|негатив|недоброжелательный', 'Врач резок, грубоват, исходит негатив, недоброжелательный');

insert into taskmanager.llm_obj (id, words_for_query, sentence) values (33, '', 'В чем проявилось названное?' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (34, 'не|соответствующий|действительности|подавляющий|эпикриз', 'не соответствующий действительности,подавляющий эпикриз');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (35, 'грубая|манера|общения|использование|резкий|слово|интонация', 'Грубая манера общения с использованием резких слов и интонаций');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (36, 'не|реагирует|на|действительность|не|видит|суть', 'Не реагирует на действительность и не видит суть');
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (37, 'в|своем|настроении|не|интересуется|пациент', 'В своем настроении, не интересуется пациентом');



insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (38,'','Здравствуйте!Что у Вас за вопрос?' );
insert into taskmanager.llm_obj (id, words_for_query, sentence) values (39,'Controller&Service&Dao&Entity|CRUD','Entity, Controller, Service,Dao - бизнес слои Hibernate для взаимодейсвия вэб-клиента и базы данных. CRUD-операции' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (40,'(Controller&Service&Dao&Entity&(Возможность&((сокращения&кода)|оптимизации)))|CRUD','Возможность сокращения кода в реализации бизнес-слоев Hibernate' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (41,'GET|POST|PUT|DELETE|Endpoint|REST','REST Api.Http-методы: GET, POST, PUT, DELETE, Endpoint' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (42,'(способы&тестирован&REST)|Rest|Api','Способы тестирования Http-методов REST Api ?' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (43,'(распростаняют&классы&слоя&нижестоящего&слоя)|CRUD','Распростаняют ли классы и интерфейсы вышестояшщего бизнес-слоя интерфейсы и классы нижестоящего бизнес слоя? Например, распростаняет ли интерфейс EmployeeService интерфейс EmployeeDao и EmployeeServiceImpl интерфейс EmployeeDaoImpl? ' );


insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (44,'','Стандартная реализация JPA - в каждом из четрех бизнес-слоев интерфейс и его имплементация. При использовании интерфейса JpaRepository/CrudRepository в Dao-слое достаточно только интерфейса-наследника' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (45,'','GET — получение данных.POST — создание нового ресурса.PUT — полное обновление существующего ресурса.DELETE — удаление ресурса.Endpoint (эндпоинт). Это адрес, к которому вы обращаетесь из вэб-клиента к Контроллеру.' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (46,'','Postman — популярный инструмент с графическим интерфейсом, позволяет создавать коллекции запросов, писать скрипты на JavaScript для автоматизации, генерировать документацию.' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (47,'','Нет. Последующий бизнес-слои содержат лишь бин предыдущего бизнес-слоя: например, Controller содержит бин Service.' );
insert into taskmanager.llm_obj (id,  words_for_query, sentence) values (48,'','Controller получает HTTP-запрос с данными (имя, email), валидирует их и вызывает UserService для создания пользователя." +
                " UserService - содержит бизнес-логику, использует UserDAO для обращения к БД.\n" +
                "UserDAO выполняет CRUD-операции непосредственно  к БД.\n" +
                "UserService возвращает результат операции.\n" +
                "Controller возвращает пользователю результат CRUD-операций. ' );


-- drop table taskmanager.discussion_llm;
create table taskmanager.discussion_llm (parent_id int, id int, child_id int);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (-1,38,39 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (-1,38,40 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (-1,38,41 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (-1,38,42 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (-1,38,43 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (38,39,48 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (38,40,44 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (38,41,45 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (38,42,46 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (38,43,47 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (39,48,-1);
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (40,44,-1 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (41,45,-1 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (42,46,-1 );
insert into taskmanager.discussion_llm (parent_id, id, child_id) values (43,47,-1 );

