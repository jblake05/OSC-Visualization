ch = 0
q = :M7

live_loop:setter do
  set :ch, [0, 2, 4, 5, 7, 9, 11].choose
  if get[:ch] == 2 or get[:ch] == 4 or get[:ch] == 9 or get[:ch] == 11
    set :q, :m7
  elsif get[:ch] == 7
    set :q, :dom7
  else
    set :q, :M7
  end
  sleep 4
end

live_loop :sine, sync: :setter do
  #controls shape, pan = x, pitch = y,
  #release = scale down, amp = size
  use_synth :saw
  use_osc "localhost", 12000
  pitch = (chord 48 + get[:ch], get[:q], num_octaves: 2).choose
  pan = rrand(-1, 1)
  release = rrand(0.3, 4)
  amp = rrand(0, 0.75)
  play pitch, amp: amp, pan: pan, release: release
  osc "1,#{pitch},#{pan},#{release},#{amp}"
  sleep [0.25, 0.5, 0.75, 1].choose
end

live_loop :sChords, sync: :setter do
  #chords make saw waves where their
  #interval/pitch is represented on screen
  use_osc "localhost", 12000
  
  use_synth :hoover
  x = chord 60 + get[:ch], get[:q]
  play (x)
  osc "2,#{x[0]},#{x[1]},#{x[2]},#{x[3]}"
  sleep 2
end

live_loop :kick, sync: :setter do
  #kick controls a screen zoom effect
  use_osc "localhost", 12000
  sample :bd_fat, amp: 3
  osc "3"
  sleep [0.25, 0.5, 1, 2].choose
end

live_loop :snar, sync: :setter do
  #snare changes background color
  use_osc "localhost", 12000
  sleep 1
  sample :sn_generic
  osc "4"
  sleep 1
end

live_loop :hh, sync: :setter do
  #hats draw x's on the screen based off
  #of rate and panning
  use_osc "localhost", 12000
  rate = rrand(0.5, 1.5)
  pan = rrand(-1, 1)
  sample :drum_cymbal_pedal, rate: rate, pan: pan
  osc "5,#{rate},#{pan}"
  sleep [0.25, 0.5, 0.75].choose
end
