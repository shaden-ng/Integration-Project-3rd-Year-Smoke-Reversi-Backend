-- Insert a sample Reversi board TODO prob wrong
INSERT INTO reversi_boards (id, cells, directions)
VALUES (
           '11111111-1111-1111-1111-111111111111',
           'EEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEE',
           'N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N,N'
       );

-- Insert a sample game
INSERT INTO games (
    game_id, lobby_id, board_id, black_player, white_player,
    current_turn, game_status, consecutive_passes, start_time, end_time
)
VALUES (
           '22222222-2222-2222-2222-222222222222',  -- game_id
           '33333333-3333-3333-3333-333333333333',  -- lobby_id
           '11111111-1111-1111-1111-111111111111',  -- board_id
           '44444444-4444-4444-4444-444444444444',  -- black_player
           '55555555-5555-5555-5555-555555555555',  -- white_player
           'BLACK',                                  -- current_turn
           'IN_PROGRESS',                            -- game_status
           0,                                        -- consecutive_passes
           NOW(),                                    -- start_time
           NULL                                      -- end_time
       );