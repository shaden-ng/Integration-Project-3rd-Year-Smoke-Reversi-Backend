-- Insert 2 players
INSERT INTO players (id, player_name, disc, is_AI)
VALUES ('11111111-1111-0000-0000-000000000001', 'AnonymousBlack', 'BLACK', false),
       ('22222222-2222-0000-0000-000000000002', 'AnonymousWhite', 'WHITE', false),
       ('33333333-3333-0000-0000-000000000003', 'Peter', 'BLACK', false),
       ('44444444-4444-0000-0000-000000000004', 'Khadid', 'WHITE', false),
       ('55555555-5555-0000-0000-000000000005', 'Miles', 'BLACK', false),
       ('66666666-6666-0000-0000-000000000006', 'Gwen', 'WHITE', false),
       ('77777777-7777-0000-0000-000000000007', 'Bot', 'WHITE', true);

-- Insert a sample Reversi board
INSERT INTO reversi_boards (id, cells, directions)
VALUES ('00000000-0000-0000-0000-000000000001',
        '[["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","WHITE","BLACK","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","BLACK","WHITE","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"],["EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY","EMPTY"]]',
        '[[-1,-1],[-1,0],[-1,1],[0,-1],[0,1],[1,-1],[1,0],[1,1]]'),
       ('00000000-0000-0000-0000-000000000002', -- board where its whites turn and black needs to be skipped
        '[["EMPTY","WHITE","BLACK","BLACK","BLACK","BLACK","BLACK","BLACK"],["WHITE","WHITE","WHITE","WHITE","WHITE","WHITE","BLACK","WHITE"],["BLACK","WHITE","BLACK","WHITE","WHITE","BLACK","WHITE","WHITE"],["EMPTY","WHITE","WHITE","WHITE","WHITE","WHITE","WHITE","WHITE"],["WHITE","WHITE","BLACK","BLACK","BLACK","WHITE","WHITE","WHITE"],["WHITE","WHITE","BLACK","WHITE","WHITE","BLACK","BLACK","WHITE"],["BLACK","BLACK","WHITE","BLACK","BLACK","BLACK","BLACK","WHITE"],["BLACK","BLACK","BLACK","BLACK","BLACK","BLACK","BLACK","WHITE"]]',
        '[[-1,-1],[-1,0],[-1,1],[0,-1],[0,1],[1,-1],[1,0],[1,1]]');

-- Insert a sample game
INSERT INTO games (game_id, lobby_id, board_id, black_player, white_player,
                   current_turn, game_status, consecutive_passes, start_time, end_time)
VALUES ('11111111-1111-1111-1111-111111111111',
        'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa',
        '00000000-0000-0000-0000-000000000001',
        '33333333-3333-0000-0000-000000000003',
        '44444444-4444-0000-0000-000000000004',
        'BLACK',
        'IN_PROGRESS',
        0,
        NOW(),
        NULL),
       ('22222222-2222-2222-2222-222222222222',
        'bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb',
        '00000000-0000-0000-0000-000000000002',
        '55555555-5555-0000-0000-000000000005',
        '66666666-6666-0000-0000-000000000006',
        'BLACK',
        'IN_PROGRESS',
        0,
        NOW(),
        NULL);

INSERT INTO game_scores (score, game_id, disc)
VALUES (2, '11111111-1111-1111-1111-111111111111', 'BLACK'),
       (2, '11111111-1111-1111-1111-111111111111', 'WHITE'),
       (39, '22222222-2222-2222-2222-222222222222', 'BLACK'),
       (25, '22222222-2222-2222-2222-222222222222', 'WHITE');