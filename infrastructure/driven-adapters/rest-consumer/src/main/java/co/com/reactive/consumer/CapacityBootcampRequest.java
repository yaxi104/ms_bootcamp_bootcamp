package co.com.reactive.consumer;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class CapacityBootcampRequest {

    private Long capacityId;
    private Long bootcampId;

    @Override
    public String toString() {
        return "CapacityBootcampRequest{" +
                "capacityId=" + capacityId +
                ", bootcampId=" + bootcampId +
                '}';
    }
}
