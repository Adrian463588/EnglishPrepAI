use std::ffi::c_void;

const CONTRACT_VERSION: i32 = 1;
const REJECTED: i32 = -1;

fn estimate(version: i32, raw: i32, size: i32, min: i32, max: i32) -> Option<i32> {
    if version != CONTRACT_VERSION
        || !(1..=200).contains(&size)
        || !(0..=size).contains(&raw)
        || !(0..=100).contains(&min)
        || !(min..=100).contains(&max)
    {
        return None;
    }
    Some(min + (2 * raw * (max - min) + size) / (2 * size))
}

#[no_mangle]
pub extern "system" fn Java_com_englishprep_ai_data_scoring_NativeItpSectionScorer_estimateV1(
    _env: *mut c_void,
    _object: *mut c_void,
    version: i32,
    raw: i32,
    size: i32,
    min: i32,
    max: i32,
) -> i32 {
    estimate(version, raw, size, min, max).unwrap_or(REJECTED)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn matches_half_up_including_boundaries() {
        for (size, min, max) in [
            (50, 31, 68),
            (40, 31, 68),
            (50, 31, 67),
            (30, 20, 50),
            (25, 20, 50),
            (40, 20, 50),
        ] {
            for raw in 0..=size {
                let scaled = f64::from(min) + f64::from(raw * (max - min)) / f64::from(size);
                assert_eq!(
                    estimate(1, raw, size, min, max),
                    Some(scaled.round() as i32)
                );
            }
        }
    }

    #[test]
    fn rejects_incompatible_or_out_of_range_input() {
        assert_eq!(estimate(2, 1, 50, 31, 68), None);
        assert_eq!(estimate(1, 1, 0, 31, 68), None);
        assert_eq!(estimate(1, 51, 50, 31, 68), None);
        assert_eq!(estimate(1, 1, 50, 68, 31), None);
        assert_eq!(estimate(1, 1, i32::MAX, i32::MIN, i32::MAX), None);
    }
}
