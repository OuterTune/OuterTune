# OuterTune issue triage

Snapshot of the open issues of `OuterTune/OuterTune` taken on 2026-12-27 (branch `lite`).
Source: GitHub REST API, `state=open`, all pages. Pull requests are not included.

- Open issues triaged: **286**
- Open pull requests at snapshot time: 14

## Categories

| Category | Meaning |
| --- | --- |
| Bug riproducibile | Bug con passi chiari e causa individuabile nel codice attuale. |
| Bug da chiarire | Bug segnalato ma senza log, passi o causa certa. |
| Richiesta di funzionalità | Miglioramento o nuova funzione. |
| Duplicato o obsoleto | Duplicato, già risolto, già implementato o coperto da una PR aperta. |
| Non più raggiungibile | Riguarda funzioni online/YouTube Music rimosse nel branch `lite` (login, sync, streaming, download, ricerca online, radio, provider liriche online, WebView di login). |
| Altro / non codice | Domande, segnalazioni non tecniche o note del progetto. |

## Summary

| Category | Count |
| --- | --- |
| Bug riproducibile | 14 |
| Bug da chiarire | 52 |
| Richiesta di funzionalità | 95 |
| Duplicato o obsoleto | 24 |
| Non più raggiungibile | 95 |
| Altro / non codice | 6 |
| **Totale** | **286** |

Priorità: Alta = crash, perdita dati o funzione principale rotta; Media = funzione locale importante o UI; Bassa = rifinitura.
Difficoltà: Bassa = modifica locale; Media = più file o logica DB/player; Alta = refactoring o funzione ampia.

## Bugs fixed or covered in this campaign

| Issue | Status |
| --- | --- |
| #1171 | Fixed in PR #1305 (song menu like state). |
| #962 | Fixed in PR #1306 (album songs sorted by track number). |
| #1127 | Fixed in PR #1308 (guard empty queue in `saveQueueToDisk`). |
| #1168, #1044 | Fixed in PR #1309 (bottom navigation switches tab from sub-pages). |
| #1172 | Fixed in PR #1310 (remove multiple songs from a playlist). |
| #661 | Fixed in PR #1311 (skip duplicate artist/genre links that violate the composite primary key). |
| #980 | Fixed in PR #1307 (grid menu icons no longer shrink when labels wrap). |

## Full list

| Issue | Title | Label | Category | Difficulty | Priority | Notes |
| --- | --- | --- | --- | --- | --- | --- |
| #9 | Information about new releases from the marked artists  | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #18 | My Top "X-Playlist" | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #24 | Player fade-in animation like YouTube Music | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #32 | Subsonic/Jellyfin support | enhancement | Richiesta di funzionalità | Alta | Media |  |
| #34 | Linux/Windows support | enhancement | Richiesta di funzionalità | Alta | Media |  |
| #36 | Crossfading | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #45 | Google assistant/ Gemini support | enhancement | Richiesta di funzionalità | Media | Bassa |  |
| #47 | Custom value of audio pitch (like NewPipe or YMusic)  | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #49 | Auto Downloading playlist's new additions for downloaded playlists | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #52 | Add the option to automatically add played songs in the library | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #55 | Traditional Chinese Mode for Kugou’s lyrics | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #68 | Artist's name error for song in playlist | bug | Non più raggiungibile | Bassa | Bassa |  |
| #74 | Sync add to library (YTM synchronization) | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #80 | Dislike Button / Dislike song | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #86 | Podcasts tab or improved podcast support.  | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #92 | Implement a "Download All" button in the artist section to enable users to effortlessly download an entire catalog of songs with a single click. | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #95 | Selecting a song in a channel top picks plays first one | bug | Non più raggiungibile | Bassa | Bassa |  |
| #97 | "play all" option near quick picks section | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #101 | Normalisation of audio tracks does not work | bug | Bug da chiarire | Media | Bassa |  |
| #105 | Filter only by local music files | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #113 | Skip silence feature can be improved  | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #114 | Number of streams/views on a song  | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #116 | Audio normalization needs to improve. | bug | Bug da chiarire | Media | Bassa |  |
| #122 | Piped / Invidious proxy support | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #126 | Improve Android Auto experience with continue playing button | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #133 | Song cache should not cache partial songs | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #142 | Album query for LRCLIB Lyrcis | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #147 | Error displaying the sound currently playing in the music queue | bug | Bug da chiarire | Media | Bassa |  |
| #179 | Custom playlist order in the playlist section | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #188 | Pause Quick Picks & a button to clear them | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #196 | Option to like/heart song in notification miniplayer | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #215 | Discussion about playback tracking url handling | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #288 | Songs multi-selection and rearranging UX improvements | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #319 | Option to disable the last played notification pop up when opening the app | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #344 | Download deletion confirmation popup | enhancement | Duplicato o obsoleto | Bassa | Bassa | Coperta dalla PR aperta #1259. |
| #346 | Different seekbar styles | enhancement | Duplicato o obsoleto | Bassa | Bassa | Coperta dalla PR aperta #401 (seekbar). |
| #347 | Disable recent activity | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #350 | View description | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #369 | Issue with Android Auto - Queue jumps back to top when scrolling | bug | Bug da chiarire | Media | Bassa |  |
| #393 | Ability not to view YouTube playlists in the library | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #395 | Our own recomendations algorithm | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #400 | Add playlists to Android Auto "For you" tab | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #410 | Latest version universal on galaxy a33 playback doesnt work | bug, insufficient logs, OEM Woes | Bug da chiarire | Media | Bassa |  |
| #412 | Supporting cross fade | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #36. |
| #413 | Music stops when closing app with stop music on task clear turned off (xiomi hyperos) | bug, OEM Woes | Bug da chiarire | Media | Bassa |  |
| #419 | Album art is extremely blurry and choppy on explore page | bug | Non più raggiungibile | Bassa | Bassa |  |
| #427 | Some tracks in local folders sometimes are not indexed | bug | Bug da chiarire | Media | Bassa |  |
| #478 | Pause icon in notification doesn't change when you pause the music | bug, needs triage | Bug da chiarire | Media | Bassa |  |
| #480 | Better gradient theming | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #484 | Incorrect alphabetical sorting order of accented letters | bug | Bug riproducibile | Alta | Bassa |  |
| #487 | Make downloaded albums show only the fully downloaded albums | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #496 | Folders for playlists | enhancement, confirmed | Duplicato o obsoleto | Bassa | Bassa | I folder per playlist sono già implementati (commit e5a04a38). |
| #512 | ability to change artist name | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #517 | Add crypto as a way to donate | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #519 | How to cast music on Sonos speakers | enhancement, OEM Woes | Richiesta di funzionalità | Bassa | Bassa |  |
| #528 | Autoplay after playlist runs out of songs | enhancement, c: Library | Richiesta di funzionalità | Media | Bassa |  |
| #533 | Album Artists with Local Media | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #534 | Cached songs section or filter | enhancement, c: Library | Richiesta di funzionalità | Bassa | Bassa |  |
| #535 | Search bar accessibility  | enhancement, c: UI | Richiesta di funzionalità | Bassa | Bassa |  |
| #554 | Local Files Artist not displaying correctly (filtering with ',') | bug | Bug riproducibile | Media | Bassa |  |
| #556 | Show album duration | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #568 | Waveform Seekbar Transition | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #572 | genres and subgenres | enhancement, confirmed | Richiesta di funzionalità | Bassa | Bassa |  |
| #573 | Remove previous tracks played from queue | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #585 | Android auto Internet search | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #606 | (option to download album art in our playlists) *or maybe add a private storage place of album art cache. | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #624 | Song pauses when you put on split screen | bug | Bug da chiarire | Media | Bassa |  |
| #637 | Provide App Signing Certificate SHA-256 Hash | enhancement | Altro / non codice | Bassa | Bassa | Richiesta di informazioni, non un bug di codice. |
| #644 | radio does not work in certain content languages | bug | Non più raggiungibile | Bassa | Bassa |  |
| #647 | Selection of all items between two | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #649 | Romanized lyrics | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #656 | Sideways lyrics | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #658 | Homepage | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #659 | Home suggestions page in Android Auto | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #661 | App keeps crashing: SQLiteConstraintException: UNIQUE constraint failed: song_artist_map.songld, song_artist_map.artistid | bug | Bug riproducibile | Media | Alta |  |
| #662 | Add ability in Android Auto to play all Artist songs while selecting Artist | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #663 | Download lyrics for downloaded songs automatically | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #665 | Downloaded songs: tags possible? | enhancement, confirmed | Richiesta di funzionalità | Bassa | Bassa |  |
| #669 | Song cover can't be proxied | bug | Non più raggiungibile | Bassa | Bassa |  |
| #677 | Automatically play songs from YT links | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #680 | Integrate SponsorBlock to Skip Non-Music Segments | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #684 | Don't always package all ABIs | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #690 | my friend can't add title on my playlist sync with youtube music | bug | Non più raggiungibile | Bassa | Bassa |  |
| #699 | Community Playlist is added to my personal playlist list | bug | Non più raggiungibile | Bassa | Bassa |  |
| #700 | Add a option to reset liked songs | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #704 | Not playing when installed in my car android stereo. | bug, insufficient logs | Bug da chiarire | Media | Bassa |  |
| #711 | Songs Download Problem | bug | Non più raggiungibile | Bassa | Bassa |  |
| #713 | Artist names display incorrectly | bug | Non più raggiungibile | Bassa | Bassa |  |
| #720 | Implement Lyrics genius for songs that don't have lyrics | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #722 | open with outertune as music player | enhancement | Duplicato o obsoleto | Bassa | Bassa |  |
| #724 | App crash / Unable to start app / IllegalArgumentException: cannot use a recycled source in createBitmap | bug, OEM Woes | Bug da chiarire | Media | Bassa |  |
| #726 | File scan not working | bug | Bug da chiarire | Media | Bassa |  |
| #732 | Player pauses when Android system theme switches (day/night mode via car lights) | bug | Bug da chiarire | Media | Bassa |  |
| #736 | Problems starting Outertune | bug, insufficient logs | Bug da chiarire | Media | Bassa |  |
| #742 | Screen on during playing | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #745 | The  music won't start | bug | Bug da chiarire | Media | Bassa |  |
| #750 | Weird audio quality | bug | Non più raggiungibile | Bassa | Bassa |  |
| #752 | Crash while migrating to 0.9.3 (DB version 19 -> 20) | bug | Bug da chiarire | Media | Media |  |
| #753 | App Crashes on Rotate | bug, insufficient logs, OEM Woes | Bug da chiarire | Media | Bassa |  |
| #757 | Dark ico | enhancement, confirmed | Richiesta di funzionalità | Bassa | Bassa |  |
| #759 | Automatically resume playback on app launch | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #763 | Tag "explicit content" don't show | bug | Non più raggiungibile | Bassa | Bassa |  |
| #770 | Ability to refetch songs streamed/downloaded in low quality | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #771 | Option to select preferred format and bitrate | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #775 | Can't change Apperance | bug | Bug da chiarire | Media | Bassa |  |
| #777 | Crash when sharing artist from artist detail page [java.lang.IllegalArgumentException: invalid beforeContentPadding] | bug | Non più raggiungibile | Bassa | Bassa |  |
| #780 | UI Bug: "Recent Activity" Section Shows Wrong Artist for Currently Playing Track | bug | Bug da chiarire | Media | Bassa |  |
| #782 | Haptics and Haptics test not working | bug | Bug da chiarire | Media | Bassa |  |
| #783 | Audio visualisation | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #784 | Go to album as menu options for song | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #787 | Scrollbar flickering / scroll bar jumping / scrollbar skipping or glitching | bug, confirmed, c: UI | Bug da chiarire | Media | Bassa |  |
| #789 | No animation on changing songs | bug | Bug da chiarire | Media | Bassa |  |
| #790 | System back gesture doesn't work on some pages. | bug | Bug da chiarire | Media | Bassa |  |
| #792 | Separate the person (v1 and v2) for word by word lyrics | enhancement, confirmed | Richiesta di funzionalità | Bassa | Bassa |  |
| #795 | Add possibility to disable autoplay starting when connecting phone to bluetooth device | enhancement | Duplicato o obsoleto | Bassa | Bassa | Coperta dalla PR aperta #1019 (toggle Bluetooth). |
| #798 | Low quality album cover art | bug | Bug da chiarire | Media | Bassa |  |
| #802 | Player background style "Gradient" doesn't work at all, shows a black background always | bug | Bug da chiarire | Media | Bassa |  |
| #804 | Cast option | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #805 | YouTube pay list suggestions | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #817 | Giant scroll bar in library + Song snapping when tapping in queue | bug | Bug da chiarire | Media | Bassa |  |
| #823 | Langauge not changing/ selected language is redundant | bug | Bug da chiarire | Media | Bassa |  |
| #827 | No Full Podcast Access | bug | Non più raggiungibile | Bassa | Bassa |  |
| #830 | Download quality is super low | bug | Non più raggiungibile | Bassa | Bassa |  |
| #832 | The app's homepage is unable to display any content. | bug | Non più raggiungibile | Bassa | Bassa |  |
| #836 | Add Library sorting options: Recently played, Recent activity | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #838 | Quick Pick Reccomendations are extremely limited | bug | Non più raggiungibile | Bassa | Bassa |  |
| #839 | Modal bottom sheet does not consume insets | bug, confirmed, c: UI | Bug riproducibile | Media | Bassa |  |
| #853 | Song Play Delay | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #870 | Editable Playlist Album cover | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #871 | add a crossfade or auto-mix feature | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #36 / #412. |
| #873 | Add a back button for accessibility | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #874 | Ability to change artists linking to YT artists in Local Files | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #878 | The app deleted all my downloaded songs | bug | Non più raggiungibile | Bassa | Bassa |  |
| #879 | Shows irrelevant thumbnails on the player screen. | bug | Non più raggiungibile | Bassa | Bassa |  |
| #880 | Add romanization option for lyrics | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #881 | Explicit Symbol for offline (Downloaded Songs) | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #883 | Playing downloaded song from artist page fetches the song online instead of locally | bug | Non più raggiungibile | Bassa | Bassa |  |
| #886 | Ui changes for lyrics parser | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #887 | Add a period to the end of the "Strict file names" option for improved consistency | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #889 | Show Recently Played Playlist After Restart | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #896 | Song search for download | bug | Non più raggiungibile | Bassa | Bassa |  |
| #899 | Text changing to Arabic after I re-enter app | bug | Bug da chiarire | Media | Bassa |  |
| #900 | add local media to library tab | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #909 | Add visual feedback when a track is added to a playlist. | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #912 | wai media notification no die if clear queue???? wai u go into resumption idle??? | bug | Bug da chiarire | Media | Bassa |  |
| #918 | Add cached tab in library | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #534 / #1159. |
| #921 | Add A-B Loop Functionality for Playback | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #922 | Crash when tapping on share button on artist screen | bug | Non più raggiungibile | Bassa | Bassa |  |
| #924 | "Now Playing" feature at the bottom | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #926 | Sort playlist by last played | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #930 | Arist menu selection show more than 3 songs | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #931 | Watch duration support for remote history | enhancement, c: Account & Sync | Non più raggiungibile | Bassa | Bassa |  |
| #934 | Library filter by downloaded | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #935 | Add To Playlist windows sort options | enhancement | Duplicato o obsoleto | Bassa | Bassa | Già implementato: AddToPlaylistDialog ha le opzioni di ordinamento. |
| #936 | Using the skip function on silent sections causes the music playback speed to become irregular. | bug | Bug da chiarire | Media | Bassa |  |
| #938 | External download problem | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #939 | Discord Presence Integration: Social SDK? | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #941 | Android auto integration for previous and forward buttons for song selection | enhancement | Duplicato o obsoleto | Bassa | Bassa | Coperta dalla PR aperta #955. |
| #958 | widgets | enhancement | Richiesta di funzionalità | Media | Bassa | Widget. |
| #962 | Local Album songs in correct order in folder view but wrong order in album view | bug | Bug riproducibile | Bassa | Alta | Corretta dalla PR #1306. |
| #964 | App Crash When I rotate the screen during the login | bug | Non più raggiungibile | Bassa | Bassa |  |
| #965 | Authentication Tokens Stored in Plaintext | bug | Non più raggiungibile | Bassa | Bassa |  |
| #966 | Add option to jump to song in playlist/folder/etc search  | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #970 | Song queue algorithm to be added or improved | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #971 | Rewrite karaoke lyrics ui | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #973 | when open the "From my Library" tab in a Artist Page, there's just an infinite loading instead showing the liked songs in the list. | bug | Non più raggiungibile | Bassa | Bassa |  |
| #980 | Track context menu icons become unreadable when text wraps | bug | Bug riproducibile | Bassa | Media | Corretta in questa campagna. |
| #982 | Export music file covers | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #983 | Artist Profile icon only gets loaded on "artist" pill | bug | Bug da chiarire | Media | Bassa |  |
| #984 | Uneven padding on dialogs | bug | Bug riproducibile | Bassa | Bassa |  |
| #985 | Swiping play next creates a jumbled queue | bug | Bug da chiarire | Media | Bassa |  |
| #988 | Sort by downloaded | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #990 | App closure ! | bug | Non più raggiungibile | Bassa | Bassa |  |
| #991 | Please add more themes 🙏 | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #992 | Please add a feature to extract the downloads in MP3 format, many donot support MKA format | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #994 | app crash upon removing downloaded song | bug | Non più raggiungibile | Bassa | Bassa |  |
| #996 | Sync with yt music doesn't work | bug | Non più raggiungibile | Bassa | Bassa |  |
| #998 | Music Player UI Layout Incorrectly positioned | bug | Bug da chiarire | Media | Bassa |  |
| #1001 | Unable To Remove Songs From Library | bug | Bug da chiarire | Media | Bassa |  |
| #1002 | MALICIOUS OUTERTUNE WEBSITE | — | Altro / non codice | Bassa | Bassa | Segnalazione su un sito esterno, non riguarda il codice. |
| #1005 | Adding multiple songs from one playlist to another only adds the first selected song | bug | Bug da chiarire | Media | Bassa |  |
| #1008 | Can't use local files, access denied error | bug | Bug da chiarire | Media | Bassa |  |
| #1009 | OuterConnect ? | enhancement | Bug da chiarire | Media | Bassa |  |
| #1010 | it delete music icon's on my phone when I'm offline ( android 13, stock android) | bug | Bug da chiarire | Media | Bassa |  |
| #1021 | Add Support for Importing Playlists from Spotify | enhancement | Richiesta di funzionalità | Media | Bassa |  |
| #1025 | Local "Year in Review" Summary | enhancement | Richiesta di funzionalità | Media | Bassa |  |
| #1029 | Implememt music playback ui from pixelplay | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1033 | App icon inside the app changes according to theme | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1035 | UI Consistency: Rounded Corners for Video Cover Art (enhancement) | — | Richiesta di funzionalità | Bassa | Bassa |  |
| #1039 | bring back the old outertune like ver. 0.9.2.1 | — | Duplicato o obsoleto | Bassa | Bassa | Richiesta di tornare a una versione precedente: non è un bug. |
| #1042 | Move to MicroG for interaction with YT API | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #1044 | Pressing Home or any button activates back gesture. | bug | Bug riproducibile | Bassa | Media | Stessa causa di #1168; corretta in questa campagna. |
| #1046 | Update button missing | bug | Duplicato o obsoleto | Bassa | Bassa | L'app non è più in sviluppo attivo; il controllo aggiornamenti è stato rimosso. |
| #1048 | Tap "shuffle" twice when I switch to another playlist to make It work | bug | Bug da chiarire | Media | Bassa |  |
| #1049 | Folder remains empty after 20k+ songs found | bug | Bug da chiarire | Media | Bassa |  |
| #1050 | Bug regarding the history of previously played songs/videos. | bug | Bug da chiarire | Media | Bassa |  |
| #1053 | seperate desktop app | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #34. |
| #1055 | Random playback songs based on the artists we have selected as favorites in our library (Radio style or not) | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1058 | I can't see the artists' music. | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1062 | The auto-downloading | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #1063 | App crashes when transferring downloaded songs to external storage after reaching a certain amount of GBs | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1065 | Ability to Disable All Images (Album Art / Playlist Art) | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1069 | Add update option on app | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1075 | Unable to search songs | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1080 | Integrate with Waze and Google Maps Navigation | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1093 | Add support for .wma (Windows Media Audio) files | enhancement | Richiesta di funzionalità | Media | Bassa |  |
| #1094 | Enhancement: Make Outer Tune available as an audio player option on Android | enhancement | Richiesta di funzionalità | Bassa | Bassa | Richiesta di funzionalità (app audio di sistema). |
| #1095 | Audio Focus | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1096 | Unsynced playlist | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1099 | Enhancement: Change song pitch | enhancement | Duplicato o obsoleto | Bassa | Bassa | Pitch/tempo sono già disponibili nel menu Advanced del player. |
| #1100 | Two questions | — | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #962 (PR #1306). |
| #1101 | Icon does not shows on TV | bug | Richiesta di funzionalità | Bassa | Bassa |  |
| #1102 | Tv Remote not compatible with app | bug | Richiesta di funzionalità | Bassa | Bassa |  |
| #1106 | Three Dot Window Options | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1114 | Add a feature to hide downloaded playlists from the downloaded songs tab | enhancement | Non più raggiungibile | Bassa | Bassa |  |
| #1115 | I can't download offline albums | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1117 | Artist icons missing in artist tab | bug | Bug da chiarire | Media | Bassa |  |
| #1118 | Proposal: Desktop & Web version for OuterTune | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #34 / #1053. |
| #1120 | No Playlist on Outer tune  | — | Non più raggiungibile | Bassa | Bassa |  |
| #1121 | Album covers not showing | bug | Bug da chiarire | Media | Bassa |  |
| #1122 | Search is not working | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1124 | Download kill app , not open again | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1127 | 💥 Crash when bluetooth radio is toggled [0.10.1] | — | Bug riproducibile | Bassa | Alta | Corretta in questa campagna: crash in saveQueueToDisk con coda vuota. |
| #1128 | Search does not work when searching | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1129 | Question about importing songs from InnerTune | — | Altro / non codice | Bassa | Bassa | Domanda di supporto. |
| #1132 | feat: Add Resume playback of the last played song after launching the application ( On/Off ) | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #759. |
| #1134 | Lyrics from Local Audio Metadata not Being Seen | bug | Richiesta di funzionalità | Bassa | Bassa |  |
| #1135 | Not sync yt playlist | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1136 | Dynamic Island | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1139 | Song added to Playlist | bug | Bug da chiarire | Media | Bassa |  |
| #1141 | Import albums from spotify | enhancement | Richiesta di funzionalità | Media | Media |  |
| #1145 | Playback screen has big gap on bottom on very small screens | bug | Bug da chiarire | Media | Bassa |  |
| #1146 | Not Opening Yt music links | — | Non più raggiungibile | Bassa | Bassa |  |
| #1152 | Sorting options for downloaded songs. | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #988. |
| #1153 | Local files' cover arts do not show up in Android Auto | bug | Bug da chiarire | Media | Bassa |  |
| #1154 | Audroid Auto suffle playback jumping to next playlist | bug | Bug da chiarire | Media | Bassa |  |
| #1156 | Add Bluetooth auto play button toggle on version 0.10.2-b1 | enhancement | Duplicato o obsoleto | Bassa | Bassa | Coperta dalla PR aperta #1019. |
| #1159 | Add cached tab in library | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #534. |
| #1161 | Playlists are not being synced with YT Music | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1163 | Radio is not working | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1164 | The playlist from YT music dont sync on OuterTune | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1166 | INTEGRATION ON YT PODCAST | — | Non più raggiungibile | Bassa | Bassa |  |
| #1167 | App crashes when I add 2 songs in a row in a playlist | bug | Bug da chiarire | Media | Bassa |  |
| #1168 | Bottom navigation bug: Tapping 'Songs' from 'History' requires two clicks to enter the page | bug | Bug riproducibile | Bassa | Alta | Corretta in questa campagna: la barra in basso tornava indietro invece di cambiare tab. |
| #1171 | Like button isn't changing instantly after clicked | bug | Bug riproducibile | Bassa | Alta | Corretta dalla PR #1305. |
| #1172 | Can't remove multiple songs from playlist at a time | bug | Bug riproducibile | Bassa | Media | Corretta in questa campagna: aggiunta l'opzione per rimuovere più brani da una playlist. |
| #1173 | Implement filter to block AI generated music | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1174 | Auto-generated queue fills with duplicate versions of the same track instead of diverse recommendations | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1175 | Crashes while offline and doesn't open at offline | bug | Bug da chiarire | Media | Bassa |  |
| #1176 | No remove songs from playlist option | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #1172. |
| #1178 | song lyrics translator. | — | Richiesta di funzionalità | Media | Bassa |  |
| #1181 | Update request | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #1046 / #1069. |
| #1183 | The app doesn't search the new song after some time in app | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1185 | App not responding | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1187 | Add Widgets | enhancement | Duplicato o obsoleto | Bassa | Bassa | Duplicato di #958. |
| #1188 | UI bug , that does not let me access the App setting menu | bug | Bug riproducibile | Media | Bassa |  |
| #1190 | Searching "null" results in a crash | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1191 | Fade-in fade-out transition between songs | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1194 | Not fully downloaded song appearing in downloaded songs | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1196 | where downloaded song?  | — | Altro / non codice | Bassa | Bassa | Domanda di supporto. |
| #1198 | Support will continue | — | Altro / non codice | Bassa | Bassa | Discussione sullo stato del progetto. |
| #1216 | No more YouTube Music features | — | Altro / non codice | Bassa | Bassa | Avviso dei maintainer: le funzioni YouTube Music non sono più supportate. |
| #1218 | image cache size | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1219 | Songs not playing | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1220 | Doesn't allow to skip over the playback for longer lengths | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1221 | Not being able to download issue | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1226 | Songs not playing | — | Non più raggiungibile | Bassa | Bassa |  |
| #1227 | Unvalidated Origin Access to WebView JavaScript Bridge in `LoginScreen` | — | Non più raggiungibile | Bassa | Bassa |  |
| #1229 | Please add word by word lyrics provider | enhancement | Richiesta di funzionalità | Media | Bassa |  |
| #1230 | can't search for songs or use the radio | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1231 | Queue reordering is broken for local songs (list gets scrambled) | bug | Bug riproducibile | Media | Media | Coperta dalla PR aperta #1274. |
| #1233 | Outertune Task Clear Problem | — | Bug da chiarire | Media | Bassa |  |
| #1234 | Song Skips during pauses | bug | Bug da chiarire | Media | Bassa |  |
| #1240 | Unable to open albums | — | Non più raggiungibile | Bassa | Bassa |  |
| #1243 | Add permanent audio focus | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1244 | Vorbis float32 decoding | enhancement | Richiesta di funzionalità | Media | Bassa |  |
| #1247 | Song thumbnail blurriness | — | Bug da chiarire | Media | Bassa |  |
| #1250 | Feature Request: Native Last.fm and ListenBrainz scrobbling | — | Richiesta di funzionalità | Media | Media |  |
| #1251 | Feature Request: Sleep timer with fade-out | — | Duplicato o obsoleto | Bassa | Bassa | Il sleep timer esiste già nel menu del player. |
| #1255 | Allow other Music players to play simultaneously... | enhancement | Richiesta di funzionalità | Media | Bassa |  |
| #1270 | Playlist issue | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1295 | Playback Error | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1296 | Some music in the application | bug | Non più raggiungibile | Bassa | Bassa |  |
| #1299 | Add a favorite/like button directly to the widget player | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1300 | data saver/skip images | enhancement | Richiesta di funzionalità | Bassa | Bassa |  |
| #1302 | Difference check between local playlist and the cloud one | enhancement | Non più raggiungibile | Bassa | Bassa |  |
