-- Insert 2 players
INSERT INTO players (id, player_name, disc)
VALUES ('11111111-1111-0000-0000-000000000001', 'Alice', 'BLACK'),
       ('22222222-2222-0000-0000-000000000002', 'Bob', 'WHITE'),
       ('33333333-3333-0000-0000-000000000003', 'Peter', 'BLACK'),
       ('44444444-4444-0000-0000-000000000004', 'Khadid', 'WHITE');

-- Insert a sample Reversi board TODO prob wrong
INSERT INTO reversi_boards (id, cells, directions)
VALUES ('00000000-0000-0000-0000-000000000001',
        '[["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","WHITE","BLACK","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","BLACK","WHITE","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"]]',
        '[[-1,-1],[-1,0],[-1,1],[0,-1],[0,1],[1,-1],[1,0],[1,1]]');

-- Insert a sample game
INSERT INTO games (game_id, lobby_id, board_id, black_player, white_player,
                   current_turn, game_status, consecutive_passes, start_time, end_time)
VALUES ('11111111-1111-1111-1111-111111111111', -- game_id
        'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', -- lobby_id
        '00000000-0000-0000-0000-000000000001', -- board_id
        '11111111-1111-0000-0000-000000000001', -- black_player
        '22222222-2222-0000-0000-000000000002', -- white_player
        'BLACK', -- current_turn
        'IN_PROGRESS', -- game_status
        0, -- consecutive_passes
        NOW(), -- start_time
        NULL -- end_time
       );