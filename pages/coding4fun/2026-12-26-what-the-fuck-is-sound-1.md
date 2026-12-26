# What the fuck is sound? Part 1

I breifly experiment with generating sound with code every now and then and always come out the other end with more questions than answers. So I looked those questions up online, got the answers and then forget those answers. Recently I decided to pay a bit more attention to sound and the math behind it than I usually do. I still have more questions than answers but that ratio is lower than it was before and that's called progress. This post is me writing my thoughts down before I forget it all forever. Too much info for a single post though so will do a few of these. All the code here will use <%= (external-link "https://fennel-lang.org/" "fennel") %> because that's what I'm using <%= (external-link "https://git.ediblemonad.dev/art-playground-love/tree" "here") %>.

To generate sound, you must generate wave:
- At first there was time. Time goes from 0 to however long time needs to go.
- At each moment, have to define a value between -1 to 1. This is the amplitude of the wave.
- Now you need to define a "moment". To do that, you specify a sample rate which is how often in a second you record the amplitude of the wave.

Some code:
```fennel
(local sample-rate 8000) ;; samples per second
(local duration 5) ;; seconds
(local sample-count (* duration sample-rate))

(fn get-amplitude [time]) ;; TODO
(fn samples->bytes [samples]) ;; TODO

(fn make-sound []
  (local samples [])
  (for [i 1 sample-count]
    (let [time (/ i sample-rate)
          amplitude (get-amplitude time)]
      (table.insert samples amplitude)))
  (samples->bytes samples))
```

One function we haven't defined is `get-amplitude` which is what defines the sound. The simplest one to make is a sine wave.

```fennel
(fn get-amplitude [t]
  (let [frequency 440]
    (math.sin (* t 2 math.pi frequency))))
```

The $2\pi{}t$ convert time `t` to phase. `math.sin` turn that into a sine wave going from -1 to 1. That gives us our simple `440Hz` sound wave (A4 piano note).

The other function we haven't defined is `samples->bytes` which is what converts the sound wave into bytes.
There are a few different binary formats we could use but to keep things simple, we can go with `u8` format that uses unsigned 8-bit integers.
Our amplitude value ranges from `-1` to `1` (floating) but for u8, the value must go from `0` to `255` (integer) so we need to adjust that.

```fennel
(fn samples->bytes [samples]
  (local bytes [])
  (each [_ sample (ipairs samples)]
    (let [byte (string.char (math.floor (* 255 (/ (+ sample 1) 2))))]
      (table.insert bytes byte)))
  (table.concat bytes))
```

The `string.char` here is a lua thing to convert our integer (unicode) to a string.

Thats all you need to generate a tone. Will do more of these posts later covering different types of sounds, different musical instruments and binary formats. Bye.
