CREATE TABLE IF NOT EXISTS operation_records (
  id INT AUTO_INCREMENT PRIMARY KEY,
  module_name VARCHAR(120) NOT NULL,
  owner_name VARCHAR(80) NOT NULL,
  status VARCHAR(40) NOT NULL,
  metric VARCHAR(40) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO operation_records (module_name, owner_name, status, metric)
VALUES ('机位/包厢实时状态看板', '运营组', 'ready', '100%');

CREATE TABLE IF NOT EXISTS tournaments (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  game_type VARCHAR(60) NOT NULL,
  description TEXT,
  store_id INT NOT NULL,
  store_name VARCHAR(120) NOT NULL,
  participation_mode VARCHAR(20) NOT NULL DEFAULT 'BOTH',
  registration_deadline DATETIME NOT NULL,
  start_time DATETIME NOT NULL,
  end_time DATETIME,
  max_participants INT DEFAULT 0,
  min_team_size INT DEFAULT 1,
  max_team_size INT DEFAULT 5,
  prize_pool DECIMAL(12,2) DEFAULT 0,
  status VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  INDEX idx_store_id (store_id),
  INDEX idx_status (status),
  INDEX idx_game_type (game_type)
);

CREATE TABLE IF NOT EXISTS teams (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(120) NOT NULL,
  logo_url VARCHAR(255),
  captain_id INT NOT NULL,
  tournament_id INT NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (tournament_id) REFERENCES tournaments(id) ON DELETE CASCADE,
  INDEX idx_tournament_id (tournament_id),
  INDEX idx_captain_id (captain_id)
);

CREATE TABLE IF NOT EXISTS team_members (
  id INT AUTO_INCREMENT PRIMARY KEY,
  team_id INT NOT NULL,
  player_id INT NOT NULL,
  player_name VARCHAR(80) NOT NULL,
  is_captain TINYINT(1) DEFAULT 0,
  joined_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE,
  INDEX idx_team_id (team_id),
  INDEX idx_player_id (player_id),
  UNIQUE KEY uk_team_player (team_id, player_id)
);

CREATE TABLE IF NOT EXISTS registrations (
  id INT AUTO_INCREMENT PRIMARY KEY,
  tournament_id INT NOT NULL,
  registration_type VARCHAR(20) NOT NULL,
  player_id INT NOT NULL,
  player_name VARCHAR(80) NOT NULL,
  team_id INT,
  status VARCHAR(20) NOT NULL DEFAULT 'REGISTERED',
  registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (tournament_id) REFERENCES tournaments(id) ON DELETE CASCADE,
  FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE SET NULL,
  INDEX idx_tournament_id (tournament_id),
  INDEX idx_player_id (player_id),
  INDEX idx_status (status),
  UNIQUE KEY uk_tournament_player (tournament_id, player_id)
);

CREATE TABLE IF NOT EXISTS match_groups (
  id INT AUTO_INCREMENT PRIMARY KEY,
  tournament_id INT NOT NULL,
  group_name VARCHAR(60) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (tournament_id) REFERENCES tournaments(id) ON DELETE CASCADE,
  INDEX idx_tournament_id (tournament_id)
);

CREATE TABLE IF NOT EXISTS match_group_members (
  id INT AUTO_INCREMENT PRIMARY KEY,
  group_id INT NOT NULL,
  participant_type VARCHAR(20) NOT NULL,
  participant_id INT NOT NULL,
  participant_name VARCHAR(120) NOT NULL,
  seed INT,
  FOREIGN KEY (group_id) REFERENCES match_groups(id) ON DELETE CASCADE,
  INDEX idx_group_id (group_id)
);

CREATE TABLE IF NOT EXISTS matches (
  id INT AUTO_INCREMENT PRIMARY KEY,
  tournament_id INT NOT NULL,
  group_id INT,
  match_round VARCHAR(60),
  participant1_type VARCHAR(20),
  participant1_id INT,
  participant1_name VARCHAR(120),
  participant2_type VARCHAR(20),
  participant2_id INT,
  participant2_name VARCHAR(120),
  match_time DATETIME,
  status VARCHAR(20) DEFAULT 'SCHEDULED',
  best_of INT DEFAULT 3,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (tournament_id) REFERENCES tournaments(id) ON DELETE CASCADE,
  FOREIGN KEY (group_id) REFERENCES match_groups(id) ON DELETE SET NULL,
  INDEX idx_tournament_id (tournament_id),
  INDEX idx_status (status)
);

CREATE TABLE IF NOT EXISTS match_results (
  id INT AUTO_INCREMENT PRIMARY KEY,
  match_id INT NOT NULL,
  winner_type VARCHAR(20),
  winner_id INT,
  winner_name VARCHAR(120),
  loser_type VARCHAR(20),
  loser_id INT,
  loser_name VARCHAR(120),
  score_winner INT DEFAULT 0,
  score_loser INT DEFAULT 0,
  match_details TEXT,
  completed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (match_id) REFERENCES matches(id) ON DELETE CASCADE,
  INDEX idx_match_id (match_id),
  INDEX idx_winner (winner_type, winner_id)
);

INSERT INTO tournaments (name, game_type, description, store_id, store_name, participation_mode, registration_deadline, start_time, max_participants, min_team_size, max_team_size, prize_pool, status)
VALUES 
('英雄联盟夏季杯', '英雄联盟', '2024夏季英雄联盟电竞馆杯赛，欢迎各路高手参加！', 1, '中心电竞馆', 'TEAM', '2024-07-15 23:59:59', '2024-07-20 14:00:00', 32, 5, 5, 5000.00, 'PUBLISHED'),
('CSGO个人挑战赛', 'CSGO', '个人竞技模式，展示你的枪法！', 1, '中心电竞馆', 'INDIVIDUAL', '2024-07-10 23:59:59', '2024-07-12 18:00:00', 64, 1, 1, 2000.00, 'PUBLISHED'),
('王者荣耀混合赛', '王者荣耀', '支持个人或战队报名，灵活参赛！', 1, '中心电竞馆', 'BOTH', '2024-07-20 23:59:59', '2024-07-25 14:00:00', 48, 3, 5, 3000.00, 'REGISTRATION_OPEN');

INSERT INTO teams (name, captain_id, tournament_id)
VALUES 
('银河战舰', 1001, 1),
('暗影猎手', 1002, 1);

INSERT INTO team_members (team_id, player_id, player_name, is_captain)
VALUES 
(1, 1001, '张三', 1),
(1, 1003, '李四', 0),
(1, 1004, '王五', 0),
(1, 1005, '赵六', 0),
(1, 1006, '钱七', 0),
(2, 1002, '孙八', 1),
(2, 1007, '周九', 0),
(2, 1008, '吴十', 0),
(2, 1009, '郑十一', 0),
(2, 1010, '王十二', 0);

INSERT INTO registrations (tournament_id, registration_type, player_id, player_name, team_id, status)
VALUES 
(1, 'TEAM', 1001, '张三', 1, 'REGISTERED'),
(1, 'TEAM', 1002, '孙八', 2, 'REGISTERED'),
(2, 'INDIVIDUAL', 2001, '玩家A', NULL, 'REGISTERED'),
(2, 'INDIVIDUAL', 2002, '玩家B', NULL, 'REGISTERED'),
(2, 'INDIVIDUAL', 2003, '玩家C', NULL, 'REGISTERED');
