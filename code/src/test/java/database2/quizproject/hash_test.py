# author: Matthew Maldari

# to test my hash + salt work
# i decided to blindfold myself and put a 7 digit code to a user called "findme"
# from select * from users, i got his hash and salt
# this program allowed me to get in his account

# import stuff, hash = SHA256(salt + value)
import hashlib
hash = "75904196a0f67183725ede75968c8e7a0b0b432566125e5e8c477f2c2bf5d3b3"
salt = "d5053eca-3b4b-47cd-b299-71eb9579d866"

# loop from 0 to 9999999
for i in range(0, 9999999):

    current = f"{i:07d}" # convert number to 7 digit string

    salted = current + salt # add salt to current

    current_hash = hashlib.sha256(salted.encode()).hexdigest() # get hash code for salted code

    if current_hash == hash: # compare current hash with ours
        print(f"Found pin: {current}")
        break