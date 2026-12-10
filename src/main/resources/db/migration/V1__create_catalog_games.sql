CREATE TABLE public.catalog_games (
    slug text PRIMARY KEY CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$'),
    title text NOT NULL CHECK (title ~ '[^[:space:]]'),
    description text NOT NULL CHECK (description ~ '[^[:space:]]')
);

GRANT USAGE ON SCHEMA public TO mundo_gamer_runtime;
GRANT SELECT ON TABLE public.catalog_games TO mundo_gamer_runtime;
