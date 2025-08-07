package com.mikepenz.iconics.typeface.library.ionicons;

import android.graphics.Typeface;
import com.mikepenz.iconics.typeface.IIcon;
import com.mikepenz.iconics.typeface.ITypeface;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.reflect.KProperty;

public final class Ionicons implements ITypeface {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Icon extends Enum implements IIcon {
        static final KProperty[] $$delegatedProperties;
        private final char character;
        public static final enum Icon ion_alert;
        public static final enum Icon ion_alert_circled;
        public static final enum Icon ion_android_add;
        public static final enum Icon ion_android_add_circle;
        public static final enum Icon ion_android_alarm_clock;
        public static final enum Icon ion_android_alert;
        public static final enum Icon ion_android_apps;
        public static final enum Icon ion_android_archive;
        public static final enum Icon ion_android_arrow_back;
        public static final enum Icon ion_android_arrow_down;
        public static final enum Icon ion_android_arrow_dropdown;
        public static final enum Icon ion_android_arrow_dropdown_circle;
        public static final enum Icon ion_android_arrow_dropleft;
        public static final enum Icon ion_android_arrow_dropleft_circle;
        public static final enum Icon ion_android_arrow_dropright;
        public static final enum Icon ion_android_arrow_dropright_circle;
        public static final enum Icon ion_android_arrow_dropup;
        public static final enum Icon ion_android_arrow_dropup_circle;
        public static final enum Icon ion_android_arrow_forward;
        public static final enum Icon ion_android_arrow_up;
        public static final enum Icon ion_android_attach;
        public static final enum Icon ion_android_bar;
        public static final enum Icon ion_android_bicycle;
        public static final enum Icon ion_android_boat;
        public static final enum Icon ion_android_bookmark;
        public static final enum Icon ion_android_bulb;
        public static final enum Icon ion_android_bus;
        public static final enum Icon ion_android_calendar;
        public static final enum Icon ion_android_call;
        public static final enum Icon ion_android_camera;
        public static final enum Icon ion_android_cancel;
        public static final enum Icon ion_android_car;
        public static final enum Icon ion_android_cart;
        public static final enum Icon ion_android_chat;
        public static final enum Icon ion_android_checkbox;
        public static final enum Icon ion_android_checkbox_blank;
        public static final enum Icon ion_android_checkbox_outline;
        public static final enum Icon ion_android_checkbox_outline_blank;
        public static final enum Icon ion_android_checkmark_circle;
        public static final enum Icon ion_android_clipboard;
        public static final enum Icon ion_android_close;
        public static final enum Icon ion_android_cloud;
        public static final enum Icon ion_android_cloud_circle;
        public static final enum Icon ion_android_cloud_done;
        public static final enum Icon ion_android_cloud_outline;
        public static final enum Icon ion_android_color_palette;
        public static final enum Icon ion_android_compass;
        public static final enum Icon ion_android_contact;
        public static final enum Icon ion_android_contacts;
        public static final enum Icon ion_android_contract;
        public static final enum Icon ion_android_create;
        public static final enum Icon ion_android_delete;
        public static final enum Icon ion_android_desktop;
        public static final enum Icon ion_android_document;
        public static final enum Icon ion_android_done;
        public static final enum Icon ion_android_done_all;
        public static final enum Icon ion_android_download;
        public static final enum Icon ion_android_drafts;
        public static final enum Icon ion_android_exit;
        public static final enum Icon ion_android_expand;
        public static final enum Icon ion_android_favorite;
        public static final enum Icon ion_android_favorite_outline;
        public static final enum Icon ion_android_film;
        public static final enum Icon ion_android_folder;
        public static final enum Icon ion_android_folder_open;
        public static final enum Icon ion_android_funnel;
        public static final enum Icon ion_android_globe;
        public static final enum Icon ion_android_hand;
        public static final enum Icon ion_android_hangout;
        public static final enum Icon ion_android_happy;
        public static final enum Icon ion_android_home;
        public static final enum Icon ion_android_image;
        public static final enum Icon ion_android_laptop;
        public static final enum Icon ion_android_list;
        public static final enum Icon ion_android_locate;
        public static final enum Icon ion_android_lock;
        public static final enum Icon ion_android_mail;
        public static final enum Icon ion_android_map;
        public static final enum Icon ion_android_menu;
        public static final enum Icon ion_android_microphone;
        public static final enum Icon ion_android_microphone_off;
        public static final enum Icon ion_android_more_horizontal;
        public static final enum Icon ion_android_more_vertical;
        public static final enum Icon ion_android_navigate;
        public static final enum Icon ion_android_notifications;
        public static final enum Icon ion_android_notifications_none;
        public static final enum Icon ion_android_notifications_off;
        public static final enum Icon ion_android_open;
        public static final enum Icon ion_android_options;
        public static final enum Icon ion_android_people;
        public static final enum Icon ion_android_person;
        public static final enum Icon ion_android_person_add;
        public static final enum Icon ion_android_phone_landscape;
        public static final enum Icon ion_android_phone_portrait;
        public static final enum Icon ion_android_pin;
        public static final enum Icon ion_android_plane;
        public static final enum Icon ion_android_playstore;
        public static final enum Icon ion_android_print;
        public static final enum Icon ion_android_radio_button_off;
        public static final enum Icon ion_android_radio_button_on;
        public static final enum Icon ion_android_refresh;
        public static final enum Icon ion_android_remove;
        public static final enum Icon ion_android_remove_circle;
        public static final enum Icon ion_android_restaurant;
        public static final enum Icon ion_android_sad;
        public static final enum Icon ion_android_search;
        public static final enum Icon ion_android_send;
        public static final enum Icon ion_android_settings;
        public static final enum Icon ion_android_share;
        public static final enum Icon ion_android_share_alt;
        public static final enum Icon ion_android_star;
        public static final enum Icon ion_android_star_half;
        public static final enum Icon ion_android_star_outline;
        public static final enum Icon ion_android_stopwatch;
        public static final enum Icon ion_android_subway;
        public static final enum Icon ion_android_sunny;
        public static final enum Icon ion_android_sync;
        public static final enum Icon ion_android_textsms;
        public static final enum Icon ion_android_time;
        public static final enum Icon ion_android_train;
        public static final enum Icon ion_android_unlock;
        public static final enum Icon ion_android_upload;
        public static final enum Icon ion_android_volume_down;
        public static final enum Icon ion_android_volume_mute;
        public static final enum Icon ion_android_volume_off;
        public static final enum Icon ion_android_volume_up;
        public static final enum Icon ion_android_walk;
        public static final enum Icon ion_android_warning;
        public static final enum Icon ion_android_watch;
        public static final enum Icon ion_android_wifi;
        public static final enum Icon ion_aperture;
        public static final enum Icon ion_archive;
        public static final enum Icon ion_arrow_down_a;
        public static final enum Icon ion_arrow_down_b;
        public static final enum Icon ion_arrow_down_c;
        public static final enum Icon ion_arrow_expand;
        public static final enum Icon ion_arrow_graph_down_left;
        public static final enum Icon ion_arrow_graph_down_right;
        public static final enum Icon ion_arrow_graph_up_left;
        public static final enum Icon ion_arrow_graph_up_right;
        public static final enum Icon ion_arrow_left_a;
        public static final enum Icon ion_arrow_left_b;
        public static final enum Icon ion_arrow_left_c;
        public static final enum Icon ion_arrow_move;
        public static final enum Icon ion_arrow_resize;
        public static final enum Icon ion_arrow_return_left;
        public static final enum Icon ion_arrow_return_right;
        public static final enum Icon ion_arrow_right_a;
        public static final enum Icon ion_arrow_right_b;
        public static final enum Icon ion_arrow_right_c;
        public static final enum Icon ion_arrow_shrink;
        public static final enum Icon ion_arrow_swap;
        public static final enum Icon ion_arrow_up_a;
        public static final enum Icon ion_arrow_up_b;
        public static final enum Icon ion_arrow_up_c;
        public static final enum Icon ion_asterisk;
        public static final enum Icon ion_at;
        public static final enum Icon ion_backspace;
        public static final enum Icon ion_backspace_outline;
        public static final enum Icon ion_bag;
        public static final enum Icon ion_battery_charging;
        public static final enum Icon ion_battery_empty;
        public static final enum Icon ion_battery_full;
        public static final enum Icon ion_battery_half;
        public static final enum Icon ion_battery_low;
        public static final enum Icon ion_beaker;
        public static final enum Icon ion_beer;
        public static final enum Icon ion_bluetooth;
        public static final enum Icon ion_bonfire;
        public static final enum Icon ion_bookmark;
        public static final enum Icon ion_bowtie;
        public static final enum Icon ion_briefcase;
        public static final enum Icon ion_bug;
        public static final enum Icon ion_calculator;
        public static final enum Icon ion_calendar;
        public static final enum Icon ion_camera;
        public static final enum Icon ion_card;
        public static final enum Icon ion_cash;
        public static final enum Icon ion_chatbox;
        public static final enum Icon ion_chatbox_working;
        public static final enum Icon ion_chatboxes;
        public static final enum Icon ion_chatbubble;
        public static final enum Icon ion_chatbubble_working;
        public static final enum Icon ion_chatbubbles;
        public static final enum Icon ion_checkmark;
        public static final enum Icon ion_checkmark_circled;
        public static final enum Icon ion_checkmark_round;
        public static final enum Icon ion_chevron_down;
        public static final enum Icon ion_chevron_left;
        public static final enum Icon ion_chevron_right;
        public static final enum Icon ion_chevron_up;
        public static final enum Icon ion_clipboard;
        public static final enum Icon ion_clock;
        public static final enum Icon ion_close;
        public static final enum Icon ion_close_circled;
        public static final enum Icon ion_close_round;
        public static final enum Icon ion_closed_captioning;
        public static final enum Icon ion_cloud;
        public static final enum Icon ion_code;
        public static final enum Icon ion_code_download;
        public static final enum Icon ion_code_working;
        public static final enum Icon ion_coffee;
        public static final enum Icon ion_compass;
        public static final enum Icon ion_compose;
        public static final enum Icon ion_connection_bars;
        public static final enum Icon ion_contrast;
        public static final enum Icon ion_crop;
        public static final enum Icon ion_cube;
        public static final enum Icon ion_disc;
        public static final enum Icon ion_document;
        public static final enum Icon ion_document_text;
        public static final enum Icon ion_drag;
        public static final enum Icon ion_earth;
        public static final enum Icon ion_easel;
        public static final enum Icon ion_edit;
        public static final enum Icon ion_egg;
        public static final enum Icon ion_eject;
        public static final enum Icon ion_email;
        public static final enum Icon ion_email_unread;
        public static final enum Icon ion_erlenmeyer_flask;
        public static final enum Icon ion_erlenmeyer_flask_bubbles;
        public static final enum Icon ion_eye;
        public static final enum Icon ion_eye_disabled;
        public static final enum Icon ion_female;
        public static final enum Icon ion_filing;
        public static final enum Icon ion_film_marker;
        public static final enum Icon ion_fireball;
        public static final enum Icon ion_flag;
        public static final enum Icon ion_flame;
        public static final enum Icon ion_flash;
        public static final enum Icon ion_flash_off;
        public static final enum Icon ion_folder;
        public static final enum Icon ion_fork;
        public static final enum Icon ion_fork_repo;
        public static final enum Icon ion_forward;
        public static final enum Icon ion_funnel;
        public static final enum Icon ion_gear_a;
        public static final enum Icon ion_gear_b;
        public static final enum Icon ion_grid;
        public static final enum Icon ion_hammer;
        public static final enum Icon ion_happy;
        public static final enum Icon ion_happy_outline;
        public static final enum Icon ion_headphone;
        public static final enum Icon ion_heart;
        public static final enum Icon ion_heart_broken;
        public static final enum Icon ion_help;
        public static final enum Icon ion_help_buoy;
        public static final enum Icon ion_help_circled;
        public static final enum Icon ion_home;
        public static final enum Icon ion_icecream;
        public static final enum Icon ion_image;
        public static final enum Icon ion_images;
        public static final enum Icon ion_information;
        public static final enum Icon ion_information_circled;
        public static final enum Icon ion_ionic;
        public static final enum Icon ion_ios_alarm;
        public static final enum Icon ion_ios_alarm_outline;
        public static final enum Icon ion_ios_albums;
        public static final enum Icon ion_ios_albums_outline;
        public static final enum Icon ion_ios_americanfootball;
        public static final enum Icon ion_ios_americanfootball_outline;
        public static final enum Icon ion_ios_analytics;
        public static final enum Icon ion_ios_analytics_outline;
        public static final enum Icon ion_ios_arrow_back;
        public static final enum Icon ion_ios_arrow_down;
        public static final enum Icon ion_ios_arrow_forward;
        public static final enum Icon ion_ios_arrow_left;
        public static final enum Icon ion_ios_arrow_right;
        public static final enum Icon ion_ios_arrow_thin_down;
        public static final enum Icon ion_ios_arrow_thin_left;
        public static final enum Icon ion_ios_arrow_thin_right;
        public static final enum Icon ion_ios_arrow_thin_up;
        public static final enum Icon ion_ios_arrow_up;
        public static final enum Icon ion_ios_at;
        public static final enum Icon ion_ios_at_outline;
        public static final enum Icon ion_ios_barcode;
        public static final enum Icon ion_ios_barcode_outline;
        public static final enum Icon ion_ios_baseball;
        public static final enum Icon ion_ios_baseball_outline;
        public static final enum Icon ion_ios_basketball;
        public static final enum Icon ion_ios_basketball_outline;
        public static final enum Icon ion_ios_bell;
        public static final enum Icon ion_ios_bell_outline;
        public static final enum Icon ion_ios_body;
        public static final enum Icon ion_ios_body_outline;
        public static final enum Icon ion_ios_bolt;
        public static final enum Icon ion_ios_bolt_outline;
        public static final enum Icon ion_ios_book;
        public static final enum Icon ion_ios_book_outline;
        public static final enum Icon ion_ios_bookmarks;
        public static final enum Icon ion_ios_bookmarks_outline;
        public static final enum Icon ion_ios_box;
        public static final enum Icon ion_ios_box_outline;
        public static final enum Icon ion_ios_briefcase;
        public static final enum Icon ion_ios_briefcase_outline;
        public static final enum Icon ion_ios_browsers;
        public static final enum Icon ion_ios_browsers_outline;
        public static final enum Icon ion_ios_calculator;
        public static final enum Icon ion_ios_calculator_outline;
        public static final enum Icon ion_ios_calendar;
        public static final enum Icon ion_ios_calendar_outline;
        public static final enum Icon ion_ios_camera;
        public static final enum Icon ion_ios_camera_outline;
        public static final enum Icon ion_ios_cart;
        public static final enum Icon ion_ios_cart_outline;
        public static final enum Icon ion_ios_chatboxes;
        public static final enum Icon ion_ios_chatboxes_outline;
        public static final enum Icon ion_ios_chatbubble;
        public static final enum Icon ion_ios_chatbubble_outline;
        public static final enum Icon ion_ios_checkmark;
        public static final enum Icon ion_ios_checkmark_empty;
        public static final enum Icon ion_ios_checkmark_outline;
        public static final enum Icon ion_ios_circle_filled;
        public static final enum Icon ion_ios_circle_outline;
        public static final enum Icon ion_ios_clock;
        public static final enum Icon ion_ios_clock_outline;
        public static final enum Icon ion_ios_close;
        public static final enum Icon ion_ios_close_empty;
        public static final enum Icon ion_ios_close_outline;
        public static final enum Icon ion_ios_cloud;
        public static final enum Icon ion_ios_cloud_download;
        public static final enum Icon ion_ios_cloud_download_outline;
        public static final enum Icon ion_ios_cloud_outline;
        public static final enum Icon ion_ios_cloud_upload;
        public static final enum Icon ion_ios_cloud_upload_outline;
        public static final enum Icon ion_ios_cloudy;
        public static final enum Icon ion_ios_cloudy_night;
        public static final enum Icon ion_ios_cloudy_night_outline;
        public static final enum Icon ion_ios_cloudy_outline;
        public static final enum Icon ion_ios_cog;
        public static final enum Icon ion_ios_cog_outline;
        public static final enum Icon ion_ios_color_filter;
        public static final enum Icon ion_ios_color_filter_outline;
        public static final enum Icon ion_ios_color_wand;
        public static final enum Icon ion_ios_color_wand_outline;
        public static final enum Icon ion_ios_compose;
        public static final enum Icon ion_ios_compose_outline;
        public static final enum Icon ion_ios_contact;
        public static final enum Icon ion_ios_contact_outline;
        public static final enum Icon ion_ios_copy;
        public static final enum Icon ion_ios_copy_outline;
        public static final enum Icon ion_ios_crop;
        public static final enum Icon ion_ios_crop_strong;
        public static final enum Icon ion_ios_download;
        public static final enum Icon ion_ios_download_outline;
        public static final enum Icon ion_ios_drag;
        public static final enum Icon ion_ios_email;
        public static final enum Icon ion_ios_email_outline;
        public static final enum Icon ion_ios_eye;
        public static final enum Icon ion_ios_eye_outline;
        public static final enum Icon ion_ios_fastforward;
        public static final enum Icon ion_ios_fastforward_outline;
        public static final enum Icon ion_ios_filing;
        public static final enum Icon ion_ios_filing_outline;
        public static final enum Icon ion_ios_film;
        public static final enum Icon ion_ios_film_outline;
        public static final enum Icon ion_ios_flag;
        public static final enum Icon ion_ios_flag_outline;
        public static final enum Icon ion_ios_flame;
        public static final enum Icon ion_ios_flame_outline;
        public static final enum Icon ion_ios_flask;
        public static final enum Icon ion_ios_flask_outline;
        public static final enum Icon ion_ios_flower;
        public static final enum Icon ion_ios_flower_outline;
        public static final enum Icon ion_ios_folder;
        public static final enum Icon ion_ios_folder_outline;
        public static final enum Icon ion_ios_football;
        public static final enum Icon ion_ios_football_outline;
        public static final enum Icon ion_ios_game_controller_a;
        public static final enum Icon ion_ios_game_controller_a_outline;
        public static final enum Icon ion_ios_game_controller_b;
        public static final enum Icon ion_ios_game_controller_b_outline;
        public static final enum Icon ion_ios_gear;
        public static final enum Icon ion_ios_gear_outline;
        public static final enum Icon ion_ios_glasses;
        public static final enum Icon ion_ios_glasses_outline;
        public static final enum Icon ion_ios_grid_view;
        public static final enum Icon ion_ios_grid_view_outline;
        public static final enum Icon ion_ios_heart;
        public static final enum Icon ion_ios_heart_outline;
        public static final enum Icon ion_ios_help;
        public static final enum Icon ion_ios_help_empty;
        public static final enum Icon ion_ios_help_outline;
        public static final enum Icon ion_ios_home;
        public static final enum Icon ion_ios_home_outline;
        public static final enum Icon ion_ios_infinite;
        public static final enum Icon ion_ios_infinite_outline;
        public static final enum Icon ion_ios_information;
        public static final enum Icon ion_ios_information_empty;
        public static final enum Icon ion_ios_information_outline;
        public static final enum Icon ion_ios_ionic_outline;
        public static final enum Icon ion_ios_keypad;
        public static final enum Icon ion_ios_keypad_outline;
        public static final enum Icon ion_ios_lightbulb;
        public static final enum Icon ion_ios_lightbulb_outline;
        public static final enum Icon ion_ios_list;
        public static final enum Icon ion_ios_list_outline;
        public static final enum Icon ion_ios_location;
        public static final enum Icon ion_ios_location_outline;
        public static final enum Icon ion_ios_locked;
        public static final enum Icon ion_ios_locked_outline;
        public static final enum Icon ion_ios_loop;
        public static final enum Icon ion_ios_loop_strong;
        public static final enum Icon ion_ios_medical;
        public static final enum Icon ion_ios_medical_outline;
        public static final enum Icon ion_ios_medkit;
        public static final enum Icon ion_ios_medkit_outline;
        public static final enum Icon ion_ios_mic;
        public static final enum Icon ion_ios_mic_off;
        public static final enum Icon ion_ios_mic_outline;
        public static final enum Icon ion_ios_minus;
        public static final enum Icon ion_ios_minus_empty;
        public static final enum Icon ion_ios_minus_outline;
        public static final enum Icon ion_ios_monitor;
        public static final enum Icon ion_ios_monitor_outline;
        public static final enum Icon ion_ios_moon;
        public static final enum Icon ion_ios_moon_outline;
        public static final enum Icon ion_ios_more;
        public static final enum Icon ion_ios_more_outline;
        public static final enum Icon ion_ios_musical_note;
        public static final enum Icon ion_ios_musical_notes;
        public static final enum Icon ion_ios_navigate;
        public static final enum Icon ion_ios_navigate_outline;
        public static final enum Icon ion_ios_nutrition;
        public static final enum Icon ion_ios_nutrition_outline;
        public static final enum Icon ion_ios_paper;
        public static final enum Icon ion_ios_paper_outline;
        public static final enum Icon ion_ios_paperplane;
        public static final enum Icon ion_ios_paperplane_outline;
        public static final enum Icon ion_ios_partlysunny;
        public static final enum Icon ion_ios_partlysunny_outline;
        public static final enum Icon ion_ios_pause;
        public static final enum Icon ion_ios_pause_outline;
        public static final enum Icon ion_ios_paw;
        public static final enum Icon ion_ios_paw_outline;
        public static final enum Icon ion_ios_people;
        public static final enum Icon ion_ios_people_outline;
        public static final enum Icon ion_ios_person;
        public static final enum Icon ion_ios_person_outline;
        public static final enum Icon ion_ios_personadd;
        public static final enum Icon ion_ios_personadd_outline;
        public static final enum Icon ion_ios_photos;
        public static final enum Icon ion_ios_photos_outline;
        public static final enum Icon ion_ios_pie;
        public static final enum Icon ion_ios_pie_outline;
        public static final enum Icon ion_ios_pint;
        public static final enum Icon ion_ios_pint_outline;
        public static final enum Icon ion_ios_play;
        public static final enum Icon ion_ios_play_outline;
        public static final enum Icon ion_ios_plus;
        public static final enum Icon ion_ios_plus_empty;
        public static final enum Icon ion_ios_plus_outline;
        public static final enum Icon ion_ios_pricetag;
        public static final enum Icon ion_ios_pricetag_outline;
        public static final enum Icon ion_ios_pricetags;
        public static final enum Icon ion_ios_pricetags_outline;
        public static final enum Icon ion_ios_printer;
        public static final enum Icon ion_ios_printer_outline;
        public static final enum Icon ion_ios_pulse;
        public static final enum Icon ion_ios_pulse_strong;
        public static final enum Icon ion_ios_rainy;
        public static final enum Icon ion_ios_rainy_outline;
        public static final enum Icon ion_ios_recording;
        public static final enum Icon ion_ios_recording_outline;
        public static final enum Icon ion_ios_redo;
        public static final enum Icon ion_ios_redo_outline;
        public static final enum Icon ion_ios_refresh;
        public static final enum Icon ion_ios_refresh_empty;
        public static final enum Icon ion_ios_refresh_outline;
        public static final enum Icon ion_ios_reload;
        public static final enum Icon ion_ios_reverse_camera;
        public static final enum Icon ion_ios_reverse_camera_outline;
        public static final enum Icon ion_ios_rewind;
        public static final enum Icon ion_ios_rewind_outline;
        public static final enum Icon ion_ios_rose;
        public static final enum Icon ion_ios_rose_outline;
        public static final enum Icon ion_ios_search;
        public static final enum Icon ion_ios_search_strong;
        public static final enum Icon ion_ios_settings;
        public static final enum Icon ion_ios_settings_strong;
        public static final enum Icon ion_ios_shuffle;
        public static final enum Icon ion_ios_shuffle_strong;
        public static final enum Icon ion_ios_skipbackward;
        public static final enum Icon ion_ios_skipbackward_outline;
        public static final enum Icon ion_ios_skipforward;
        public static final enum Icon ion_ios_skipforward_outline;
        public static final enum Icon ion_ios_snowy;
        public static final enum Icon ion_ios_speedometer;
        public static final enum Icon ion_ios_speedometer_outline;
        public static final enum Icon ion_ios_star;
        public static final enum Icon ion_ios_star_half;
        public static final enum Icon ion_ios_star_outline;
        public static final enum Icon ion_ios_stopwatch;
        public static final enum Icon ion_ios_stopwatch_outline;
        public static final enum Icon ion_ios_sunny;
        public static final enum Icon ion_ios_sunny_outline;
        public static final enum Icon ion_ios_telephone;
        public static final enum Icon ion_ios_telephone_outline;
        public static final enum Icon ion_ios_tennisball;
        public static final enum Icon ion_ios_tennisball_outline;
        public static final enum Icon ion_ios_thunderstorm;
        public static final enum Icon ion_ios_thunderstorm_outline;
        public static final enum Icon ion_ios_time;
        public static final enum Icon ion_ios_time_outline;
        public static final enum Icon ion_ios_timer;
        public static final enum Icon ion_ios_timer_outline;
        public static final enum Icon ion_ios_toggle;
        public static final enum Icon ion_ios_toggle_outline;
        public static final enum Icon ion_ios_trash;
        public static final enum Icon ion_ios_trash_outline;
        public static final enum Icon ion_ios_undo;
        public static final enum Icon ion_ios_undo_outline;
        public static final enum Icon ion_ios_unlocked;
        public static final enum Icon ion_ios_unlocked_outline;
        public static final enum Icon ion_ios_upload;
        public static final enum Icon ion_ios_upload_outline;
        public static final enum Icon ion_ios_videocam;
        public static final enum Icon ion_ios_videocam_outline;
        public static final enum Icon ion_ios_volume_high;
        public static final enum Icon ion_ios_volume_low;
        public static final enum Icon ion_ios_wineglass;
        public static final enum Icon ion_ios_wineglass_outline;
        public static final enum Icon ion_ios_world;
        public static final enum Icon ion_ios_world_outline;
        public static final enum Icon ion_ipad;
        public static final enum Icon ion_iphone;
        public static final enum Icon ion_ipod;
        public static final enum Icon ion_jet;
        public static final enum Icon ion_key;
        public static final enum Icon ion_knife;
        public static final enum Icon ion_laptop;
        public static final enum Icon ion_leaf;
        public static final enum Icon ion_levels;
        public static final enum Icon ion_lightbulb;
        public static final enum Icon ion_link;
        public static final enum Icon ion_load_a;
        public static final enum Icon ion_load_b;
        public static final enum Icon ion_load_c;
        public static final enum Icon ion_load_d;
        public static final enum Icon ion_location;
        public static final enum Icon ion_lock_combination;
        public static final enum Icon ion_locked;
        public static final enum Icon ion_log_in;
        public static final enum Icon ion_log_out;
        public static final enum Icon ion_loop;
        public static final enum Icon ion_magnet;
        public static final enum Icon ion_male;
        public static final enum Icon ion_man;
        public static final enum Icon ion_map;
        public static final enum Icon ion_medkit;
        public static final enum Icon ion_merge;
        public static final enum Icon ion_mic_a;
        public static final enum Icon ion_mic_b;
        public static final enum Icon ion_mic_c;
        public static final enum Icon ion_minus;
        public static final enum Icon ion_minus_circled;
        public static final enum Icon ion_minus_round;
        public static final enum Icon ion_model_s;
        public static final enum Icon ion_monitor;
        public static final enum Icon ion_more;
        public static final enum Icon ion_mouse;
        public static final enum Icon ion_music_note;
        public static final enum Icon ion_navicon;
        public static final enum Icon ion_navicon_round;
        public static final enum Icon ion_navigate;
        public static final enum Icon ion_network;
        public static final enum Icon ion_no_smoking;
        public static final enum Icon ion_nuclear;
        public static final enum Icon ion_outlet;
        public static final enum Icon ion_paintbrush;
        public static final enum Icon ion_paintbucket;
        public static final enum Icon ion_paper_airplane;
        public static final enum Icon ion_paperclip;
        public static final enum Icon ion_pause;
        public static final enum Icon ion_person;
        public static final enum Icon ion_person_add;
        public static final enum Icon ion_person_stalker;
        public static final enum Icon ion_pie_graph;
        public static final enum Icon ion_pin;
        public static final enum Icon ion_pinpoint;
        public static final enum Icon ion_pizza;
        public static final enum Icon ion_plane;
        public static final enum Icon ion_planet;
        public static final enum Icon ion_play;
        public static final enum Icon ion_playstation;
        public static final enum Icon ion_plus;
        public static final enum Icon ion_plus_circled;
        public static final enum Icon ion_plus_round;
        public static final enum Icon ion_podium;
        public static final enum Icon ion_pound;
        public static final enum Icon ion_power;
        public static final enum Icon ion_pricetag;
        public static final enum Icon ion_pricetags;
        public static final enum Icon ion_printer;
        public static final enum Icon ion_pull_request;
        public static final enum Icon ion_qr_scanner;
        public static final enum Icon ion_quote;
        public static final enum Icon ion_radio_waves;
        public static final enum Icon ion_record;
        public static final enum Icon ion_refresh;
        public static final enum Icon ion_reply;
        public static final enum Icon ion_reply_all;
        public static final enum Icon ion_ribbon_a;
        public static final enum Icon ion_ribbon_b;
        public static final enum Icon ion_sad;
        public static final enum Icon ion_sad_outline;
        public static final enum Icon ion_scissors;
        public static final enum Icon ion_search;
        public static final enum Icon ion_settings;
        public static final enum Icon ion_share;
        public static final enum Icon ion_shuffle;
        public static final enum Icon ion_skip_backward;
        public static final enum Icon ion_skip_forward;
        public static final enum Icon ion_social_android;
        public static final enum Icon ion_social_android_outline;
        public static final enum Icon ion_social_angular;
        public static final enum Icon ion_social_angular_outline;
        public static final enum Icon ion_social_apple;
        public static final enum Icon ion_social_apple_outline;
        public static final enum Icon ion_social_bitcoin;
        public static final enum Icon ion_social_bitcoin_outline;
        public static final enum Icon ion_social_buffer;
        public static final enum Icon ion_social_buffer_outline;
        public static final enum Icon ion_social_chrome;
        public static final enum Icon ion_social_chrome_outline;
        public static final enum Icon ion_social_codepen;
        public static final enum Icon ion_social_codepen_outline;
        public static final enum Icon ion_social_css3;
        public static final enum Icon ion_social_css3_outline;
        public static final enum Icon ion_social_designernews;
        public static final enum Icon ion_social_designernews_outline;
        public static final enum Icon ion_social_dribbble;
        public static final enum Icon ion_social_dribbble_outline;
        public static final enum Icon ion_social_dropbox;
        public static final enum Icon ion_social_dropbox_outline;
        public static final enum Icon ion_social_euro;
        public static final enum Icon ion_social_euro_outline;
        public static final enum Icon ion_social_facebook;
        public static final enum Icon ion_social_facebook_outline;
        public static final enum Icon ion_social_foursquare;
        public static final enum Icon ion_social_foursquare_outline;
        public static final enum Icon ion_social_freebsd_devil;
        public static final enum Icon ion_social_github;
        public static final enum Icon ion_social_github_outline;
        public static final enum Icon ion_social_google;
        public static final enum Icon ion_social_google_outline;
        public static final enum Icon ion_social_googleplus;
        public static final enum Icon ion_social_googleplus_outline;
        public static final enum Icon ion_social_hackernews;
        public static final enum Icon ion_social_hackernews_outline;
        public static final enum Icon ion_social_html5;
        public static final enum Icon ion_social_html5_outline;
        public static final enum Icon ion_social_instagram;
        public static final enum Icon ion_social_instagram_outline;
        public static final enum Icon ion_social_javascript;
        public static final enum Icon ion_social_javascript_outline;
        public static final enum Icon ion_social_linkedin;
        public static final enum Icon ion_social_linkedin_outline;
        public static final enum Icon ion_social_markdown;
        public static final enum Icon ion_social_nodejs;
        public static final enum Icon ion_social_octocat;
        public static final enum Icon ion_social_pinterest;
        public static final enum Icon ion_social_pinterest_outline;
        public static final enum Icon ion_social_python;
        public static final enum Icon ion_social_reddit;
        public static final enum Icon ion_social_reddit_outline;
        public static final enum Icon ion_social_rss;
        public static final enum Icon ion_social_rss_outline;
        public static final enum Icon ion_social_sass;
        public static final enum Icon ion_social_skype;
        public static final enum Icon ion_social_skype_outline;
        public static final enum Icon ion_social_snapchat;
        public static final enum Icon ion_social_snapchat_outline;
        public static final enum Icon ion_social_tumblr;
        public static final enum Icon ion_social_tumblr_outline;
        public static final enum Icon ion_social_tux;
        public static final enum Icon ion_social_twitch;
        public static final enum Icon ion_social_twitch_outline;
        public static final enum Icon ion_social_twitter;
        public static final enum Icon ion_social_twitter_outline;
        public static final enum Icon ion_social_usd;
        public static final enum Icon ion_social_usd_outline;
        public static final enum Icon ion_social_vimeo;
        public static final enum Icon ion_social_vimeo_outline;
        public static final enum Icon ion_social_whatsapp;
        public static final enum Icon ion_social_whatsapp_outline;
        public static final enum Icon ion_social_windows;
        public static final enum Icon ion_social_windows_outline;
        public static final enum Icon ion_social_wordpress;
        public static final enum Icon ion_social_wordpress_outline;
        public static final enum Icon ion_social_yahoo;
        public static final enum Icon ion_social_yahoo_outline;
        public static final enum Icon ion_social_yen;
        public static final enum Icon ion_social_yen_outline;
        public static final enum Icon ion_social_youtube;
        public static final enum Icon ion_social_youtube_outline;
        public static final enum Icon ion_soup_can;
        public static final enum Icon ion_soup_can_outline;
        public static final enum Icon ion_speakerphone;
        public static final enum Icon ion_speedometer;
        public static final enum Icon ion_spoon;
        public static final enum Icon ion_star;
        public static final enum Icon ion_stats_bars;
        public static final enum Icon ion_steam;
        public static final enum Icon ion_stop;
        public static final enum Icon ion_thermometer;
        public static final enum Icon ion_thumbsdown;
        public static final enum Icon ion_thumbsup;
        public static final enum Icon ion_toggle;
        public static final enum Icon ion_toggle_filled;
        public static final enum Icon ion_transgender;
        public static final enum Icon ion_trash_a;
        public static final enum Icon ion_trash_b;
        public static final enum Icon ion_trophy;
        public static final enum Icon ion_tshirt;
        public static final enum Icon ion_tshirt_outline;
        public static final enum Icon ion_umbrella;
        public static final enum Icon ion_university;
        public static final enum Icon ion_unlocked;
        public static final enum Icon ion_upload;
        public static final enum Icon ion_usb;
        public static final enum Icon ion_videocamera;
        public static final enum Icon ion_volume_high;
        public static final enum Icon ion_volume_low;
        public static final enum Icon ion_volume_medium;
        public static final enum Icon ion_volume_mute;
        public static final enum Icon ion_wand;
        public static final enum Icon ion_waterdrop;
        public static final enum Icon ion_wifi;
        public static final enum Icon ion_wineglass;
        public static final enum Icon ion_woman;
        public static final enum Icon ion_wrench;
        public static final enum Icon ion_xbox;
        private static final Icon[] ivW;
        private final Lazy typeface$delegate;

        static {
        }

        private Icon(String s, int v, char c) {
            super(s, v);
            this.character = c;
            this.typeface$delegate = LazyKt.Wwwwwww(Ionicons.Icon.typeface.2.ivX);
        }

        @Override  // com.mikepenz.iconics.typeface.IIcon
        public char getCharacter() {
            return this.character;
        }

        @Override  // com.mikepenz.iconics.typeface.IIcon
        public String getFormattedName() {
        }

        @Override  // com.mikepenz.iconics.typeface.IIcon
        public String getName() {
            return this.name();
        }

        @Override  // com.mikepenz.iconics.typeface.IIcon
        public ITypeface getTypeface() {
        }

        public static Icon valueOf(String s) {
            return (Icon)Enum.valueOf(Icon.class, s);
        }

        public static Icon[] values() {
        }
    }

    static final KProperty[] $$delegatedProperties;
    public static final Ionicons INSTANCE;
    private static final Lazy characters$delegate;

    static {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getAuthor() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public Map getCharacters() {
        KProperty kProperty0 = Ionicons.$$delegatedProperties[0];
        return (Map)Ionicons.characters$delegate.getValue();
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getDescription() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getFontName() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public int getFontRes() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public IIcon getIcon(String s) {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public int getIconCount() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public List getIcons() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getLicense() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getLicenseUrl() {
        return "https://github.com/driftyco/ionicons/blob/master/LICENSE";
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getMappingPrefix() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public Typeface getRawTypeface() {
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getUrl() {
        return "http://ionicons.com/";
    }

    @Override  // com.mikepenz.iconics.typeface.ITypeface
    public String getVersion() {
    }
}

