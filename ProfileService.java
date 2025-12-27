package com.examly.springapp.service;

import java.util.*;
import com.examly.springapp.model.*;

public interface ProfileService {
Profile addProfile(Profile profile);
List<Profile> getAllProfiles();
Optional<Profile> getProfile(Long id);
Profile updateProfile(Long id, Profile profile);
}
