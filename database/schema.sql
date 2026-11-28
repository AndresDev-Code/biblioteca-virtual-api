--
-- PostgreSQL database dump
--

\restrict 6lrVGbpoBwq7CCdlpNRNqhkTewSdePGI7DWkv0P9i0Vda4Nspn7CTpxhh0iMeg6

-- Dumped from database version 18.4
-- Dumped by pg_dump version 18.4

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: libro; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.libro (
    id_libro integer NOT NULL,
    titulo character varying(200) NOT NULL,
    autor character varying(150) NOT NULL,
    isbn character varying(13),
    categoria character varying(100),
    portada character varying(255)
);


--
-- Name: libro_id_libro_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.libro_id_libro_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: libro_id_libro_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.libro_id_libro_seq OWNED BY public.libro.id_libro;


--
-- Name: prestamo; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.prestamo (
    id_prestamo integer NOT NULL,
    fecha_prestamo date NOT NULL,
    estado character varying(30) NOT NULL,
    id_usuario integer NOT NULL,
    id_libro integer NOT NULL,
    fecha_limite date,
    fecha_devolucion date
);


--
-- Name: prestamo_id_prestamo_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.prestamo_id_prestamo_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: prestamo_id_prestamo_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.prestamo_id_prestamo_seq OWNED BY public.prestamo.id_prestamo;


--
-- Name: usuario; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.usuario (
    id_usuario integer NOT NULL,
    nombre character varying(100) NOT NULL,
    correo character varying(150) NOT NULL,
    rol character varying(30) DEFAULT 'ESTUDIANTE'::character varying NOT NULL,
    estado character varying(20) DEFAULT 'ACTIVO'::character varying NOT NULL,
    CONSTRAINT chk_usuario_estado CHECK (((estado)::text = ANY ((ARRAY['ACTIVO'::character varying, 'INACTIVO'::character varying])::text[]))),
    CONSTRAINT chk_usuario_rol CHECK (((rol)::text = ANY ((ARRAY['ESTUDIANTE'::character varying, 'BIBLIOTECARIO'::character varying, 'ADMINISTRADOR'::character varying])::text[])))
);


--
-- Name: usuario_id_usuario_seq; Type: SEQUENCE; Schema: public; Owner: -
--

CREATE SEQUENCE public.usuario_id_usuario_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- Name: usuario_id_usuario_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: -
--

ALTER SEQUENCE public.usuario_id_usuario_seq OWNED BY public.usuario.id_usuario;


--
-- Name: vista_prestamos; Type: VIEW; Schema: public; Owner: -
--

CREATE VIEW public.vista_prestamos AS
 SELECT u.nombre AS usuario,
    l.titulo AS libro,
    p.fecha_prestamo,
    p.estado
   FROM ((public.prestamo p
     JOIN public.usuario u ON ((p.id_usuario = u.id_usuario)))
     JOIN public.libro l ON ((p.id_libro = l.id_libro)));


--
-- Name: libro id_libro; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.libro ALTER COLUMN id_libro SET DEFAULT nextval('public.libro_id_libro_seq'::regclass);


--
-- Name: prestamo id_prestamo; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.prestamo ALTER COLUMN id_prestamo SET DEFAULT nextval('public.prestamo_id_prestamo_seq'::regclass);


--
-- Name: usuario id_usuario; Type: DEFAULT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.usuario ALTER COLUMN id_usuario SET DEFAULT nextval('public.usuario_id_usuario_seq'::regclass);


--
-- Name: libro libro_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.libro
    ADD CONSTRAINT libro_pkey PRIMARY KEY (id_libro);


--
-- Name: prestamo prestamo_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.prestamo
    ADD CONSTRAINT prestamo_pkey PRIMARY KEY (id_prestamo);


--
-- Name: usuario usuario_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.usuario
    ADD CONSTRAINT usuario_pkey PRIMARY KEY (id_usuario);


--
-- Name: uq_libro_isbn; Type: INDEX; Schema: public; Owner: -
--

CREATE UNIQUE INDEX uq_libro_isbn ON public.libro USING btree (isbn);


--
-- Name: uq_prestamo_libro_activo; Type: INDEX; Schema: public; Owner: -
--

CREATE UNIQUE INDEX uq_prestamo_libro_activo ON public.prestamo USING btree (id_libro) WHERE ((estado)::text = 'ACTIVO'::text);


--
-- Name: uq_usuario_correo_normalizado; Type: INDEX; Schema: public; Owner: -
--

CREATE UNIQUE INDEX uq_usuario_correo_normalizado ON public.usuario USING btree (lower(TRIM(BOTH FROM correo)));


--
-- Name: prestamo fk_prestamo_libro; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.prestamo
    ADD CONSTRAINT fk_prestamo_libro FOREIGN KEY (id_libro) REFERENCES public.libro(id_libro);


--
-- Name: prestamo fk_prestamo_usuario; Type: FK CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.prestamo
    ADD CONSTRAINT fk_prestamo_usuario FOREIGN KEY (id_usuario) REFERENCES public.usuario(id_usuario);


--
-- PostgreSQL database dump complete
--

\unrestrict 6lrVGbpoBwq7CCdlpNRNqhkTewSdePGI7DWkv0P9i0Vda4Nspn7CTpxhh0iMeg6

