.class public Lc/d/b/a/e/a/ea2;
.super Lc/d/b/a/e/a/z82;
.source ""


# static fields
.field public static A:Ljava/util/concurrent/ExecutorService; = null

.field public static B:Lc/d/b/a/e/a/pn1; = null

.field public static final C:Ljava/lang/Object;

.field public static final D:Ljava/lang/String; = "ea2"

.field public static E:Z = false

.field public static F:J

.field public static z:Lc/d/b/a/e/a/g52;


# instance fields
.field public final v:Z

.field public final w:Ljava/lang/String;

.field public x:Lc/d/b/a/e/a/kb2;

.field public final y:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ea2;->C:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;ZI)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/z82;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lc/d/b/a/e/a/ea2;->w:Ljava/lang/String;

    iput-boolean p3, p0, Lc/d/b/a/e/a/ea2;->v:Z

    iput p4, p0, Lc/d/b/a/e/a/ea2;->y:I

    return-void
.end method

.method public static l(Landroid/content/Context;Z)Lc/d/b/a/e/a/eb2;
    .locals 8

    sget-object v0, Lc/d/b/a/e/a/z82;->u:Lc/d/b/a/e/a/eb2;

    if-nez v0, :cond_4

    sget-object v0, Lc/d/b/a/e/a/ea2;->C:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lc/d/b/a/e/a/z82;->u:Lc/d/b/a/e/a/eb2;

    if-nez v1, :cond_3

    const-string v1, "pPUxBYyr76piI8i0eva67UkfRUCvzuFdlUmAk6Mi2Tw="

    const-string v2, "GFrmnxYKNIGZPJUODNtO8M9siIwHhOhU4ryhsF5PLfqXpB2ZEpYZqQBdRwUoH8nP1MRnhRga5G5RyQmwTBJN1OqA7qfHTvVk3VUnd91fkwFnjLLM0HL3wuVOXAtn2U/4sfup/iNAARuslryiuhKxsHlwtW0FtxgpvWYs+EKp14BwOjF7Wzl+aRzgN7XSlrjlIL8q5rHteerayf5dN9WpSpL7WnKqFCRgYyN1Zel/Ed2ltLeLsBMWR5pF+3AkZtMVM/l/f/yjH6He0Nb+PZGv00x7BaGz4gBCT6kCW4Z/2wNAcs0w3Wc3PWpd0y3chxZ3LX5+gqvTDrQaeIbw0NvNpKTz1o9FRW5x2Uzqa0ORGLcWZZldovu/Lk9uQBIIHIy5L+svniFbmZ/5h5xhvnjBIoQjwozZMTbN2k+B3aMmgAqKqEoktCTvTHO8g4VN2XnZ9I/7LDd2E2QEOH3l7HUiI6JNUDI3wYygJSeIoCXbs7CmFpROBvtr8UzGgxWim38ijVH0+jRK5/0uMJMKhsW/BUd4S6uJ8c8ojfzMAQLY00KqDYN+P7rUrU4aEiF3GwIfA66aCOuYu4d7DbU/O9yNBRB1tNlT68zEo8NH3Kcpiov7t/PVh1CqaSC8pfv5QkUs0Omm3Nbn9ADb2/zPIF20CoVPaJBSrUxewCaJWId/zFv8FNIz9SkzFvxkiZt9yLpgQw/v/+iZnOU/mzfQvG/jKrcx9XSpOyFEtT5pHUoTARoMvNo+5fecOacOpf9ebECjYIaqaUh30XAnhtfNYN+1AIEKO0p4dUG3Vp4fQEwpUP0d7r8qybnZsAhugy00KduVLXlyvHVHgZqOTnOFYWXn3NvGZMCPzU9onrZprVrl1XAjwhC/ywN5pAkDznm1lm8zzglhqWkr/zmNVbRAw2OJI0m7YKhUgPTDXdNOgFHQgPju43cezdAAG28GyiGLn3cHuiDQmcW+gh+kqFk7TfjZuUnxliU3UtqZAnTu6h2pa8K7osyrMvtUBWbF7o7sDKJt++H1yaajcJKrJxyvtxCo9JOkypQ8pDQQpcLVo1nPOpGjRrS9WRe6Xp4nJbg2OPoIvM+HcDbfHQ0Wt5tl7PnTZyVp3K0n2elPUDBBe5+lmRa2hVtGlIejwOSSCN2icc5BqqnjA/Tg+fdCMTWivFGyK7O6clpDCsJEaFz1yChmAQ3YtMGB7jOtf4Ul3kq4IJALTdRg9PJNfs/9Q8Me/7opvsQL0v9sRpXA9cpHZL/u8PuBguxL1/LuNEGUFEWgWJ0UsQQYnUchYNaiFCsW/ZGUb3DKYEEo3fb9C5W4rojj+2G/WL6htz5vxAijs9B3MpludVbZt8Lc2I/p7VSvMvX8jNhFR7tH49NvE0rUwJATDxJFOtD3gO7Iw8j0Ny/U90MBm5ILCuLCRGjNs2ZT6eiHmytWRY+8Gg2jOiPG3anOO0nIfe6IjR1ZkkVbt+hZ9NG8nXY4FCLm5svINYRgbDn7VatcOFURElBNfXAKgnviGCH2y6+tQ1b6RAmYOTnKHMpewGw8xjGNZ4YpGLY12zfhLlEJ73/C8ZbZoWkDd8zMmu83BJ1HeRBSqfE6f4qfUbIQ6bJuD/6u884/C372cODGQjRxaJ1BUN7ewhfRZgjFz2P7+F8RXkpVosnbQ5eyN70HYeY10eO/X5prtoskpE9o2HspbSf3NBXVq8wNJzLKfeTeavNUAdbLqEcCk1hkZ1D9WyOotHVvucjfY/4x9tlTfdB8/j1he3WEWKx+FKxIrxBnDnCz5/ut13OzuPlL28xUMsn4dU3eVMYcnHQN26Sk9OW5V3t4I0zget0VoqV26PE6NacgPSuR7LOzaNIPsafVzJEv8rNvyLmMAxGIGbpKoW/EwS1SdLSPyNd5nX0JSpaYz2RU73AvRsxCGRtYI+8ncwt0qxCACengcYPDgcj8xFwogkvhUPRw7tGyVzX6YgCjVQlbmhwqO8yiOhKkOJk8rxma2n+1Pjdg++QRv5151e2ABDJjk7JVta5EAxLMouuHjRLYLvQB/mzzBtphc3m4FTa9WE2hHR+g8CVcbq7KO4EttKOpUN6pI4JFFh7PagJRmUTirvdWEy0JufuQtjxeRZjFDzJ1jRKsipmM7XqEnw3mYE1UnH8bFy+S7vCHMN1PWHPwk+SsMa0jYPqFjebgys/HxQRXEQALzZSDguGxZrW4SjpKw0GmUVfVaw5anNP/wmxX3swyzPe+zOriGgB50ysV90nUvnjZbU8y0BJW6xycx0LS7CSLXGyw0/12CEhirqtv04Rz1zkqWPYuDyBTreIGq5PoPqNbt1FJ56psKRlKHU3P9KtCnMgSmArASXdVe38v/VlTF5RHVjdp2F1tTs0Q/p6JGdqDaC7gJKGckId67/IXisSMV00qRY4KjreuoVEO5YpCqe9KKJPwEicKShIwK1zKM68CQVKlY0dnvey+r88ePSdhmTdmwT5P+V8jKipnzVfm63cIncfWRfWgnOPyO97zq8BTQQNXaPVbxk7Y5kNnLOJe7rYIcoXQ9v4QmvjwB0W9Nea4cBE0+WoYbCrAY0asZs9j46upGSjrT57uftW9omp6ELDBdTmx88gqIPqdhIAFjb+ABnARTKtaeuU3xcKp5X6pBbyuX7v4EszG3ESzgvbrVXmx1n9msUCLKV+RPi5VdqFrzIdBeiEfHuz+/BvbWhKtBhyPDD6rwI0PsoUqhTum/ApvcwVv9MPFSo4OsVTGJMxAGCMNsCH1gplIGa1oLnx/5P2JZ35SLDRKmAbiO+orJsCnE/XPsHFgYF+oY7kSUW9rzoOfB9f5ALJXMm+oXaNE4lxx7RvQxMB8P5mZpXiIeusEHtoEFpEOXEbpkykAIl+I/cBMakViMbdOB1Dnxk14EV+/pG4ZPINQd2tW8KKxkX/3US2zqeeaNrS1NQ2a+xi+R3yE/M5Ga0WT3ted/4zd4QG1O/IdP9Y67VsjTq+ldosRHZ7cItzU3GsSsX4TBklPGeXotwr84Gv1juCZa2f0nBD5aD8qV4R7nrqm+BaZys51GXpJ0aEFTIyLJpO8RWO7sWtxpyTe2fVdNG5VMJbuH60QxzVGw6cF9c8JtxCK1MkadX1sy7+9HBkd5i5wPpp+Zrg76JXpaXe50QWUWE4piWQshUiB0S4o0JE1ODiAI23qKhhtAt5Mtlgm9h7Z6YVPMG2RW0/+u6phPDZw4u0IEGJoA+7FnFMrs7WrnEUkHIK91nHv023QlY8InAy8AKuTeeKdxEqeTEeysR0ujan6/uXHIP29vey1zXvkP3ZyHb4b6//wipYJuHMGVmClh/+fOI07MOAe9R9z2V5zQpwMuNqnmhHsUAsFyGgK6AHKOkjGiyDl/s41oxcD5IeVAFR8VgMj3X5skvA8gHTQk5ffU24H3SwIrTDb5xrBkpyswmmGJoSRsVB1NdtXDILbEw2A/E+ex/oD5hVLoD0VLRWVN+bs8t/KcqqwbAY8Dop9hhjg9PGQKY+GOuMdMol9GAliGU865fzVnhCnJR78b+sfSgM6HaSMikEHVdyuwd2vLtNgvdWO+ZpPUjO8t5rLWS6zE1dtSVTMf2dAeB2IeTcb384n+yn2GYR1s80Yra5clNWuP4SthUx8e0UlTONKCIsUrVDM0xqzD2UuJxTQ3G8Y6kRDPH6wVTRwnieWNqXrgF82ANjfeyy7pn7CMKSFrMZ3V4qf2XQZFjgkJVCWIlWJaJS2ONhN65kNxNpLkwuGBFYlidrda67rv10KPxKKhpkrc7Bk6KWPT4ao5C24zVjewoTAN4aV4MQXp6gYUBfDBGJ0+CrJwqkEFnOytq1HkQkLlws6AIKvLHpS/TpyFawLBeJbPZxZvYnNv8JgInC1UW2T852IUYRYsLjtfQBxhr2AZZyuhcTPyvogH6SBgKyQOdmJnfFrGUAhAsdJx4FPEYlTsUfve751j1Ea/eO0T+iOqSen22t11k9SSFvX9yLYOtTAl0Nd9VCg5pSXcr6IMDSJmOv59XsomXnArCVXvLFubYGq5JBJrxsnYjBzDVvroCdn9/2VLFGV6DqZ7SXRMYnkjWFDv4zEBZ1dWLu/q/RiPhH1keArZ9q2o5ws9x1du73E+iFAUv47iHW7n8rw+k6JBU3+GZzEfDNtE3naBkSYUTtrJJT8fqmOEx1KfsHd3YXKddvtPF8HW9DDsAdbFLNk3c82aHG2Zv/piQ8w+tXU65etEkgV/dhr+QV9tXdfCHqv88Ar/y40zSGDEqJbLBTzWYWxQCBs2lhbZFv9LZReidFTJJbd5JXlvkqF7wPShi3jSqzTOAkXm0rTTmZ8Hvhe9WWEwYB4uEQjbCoWtcd9ZKITAluZaxRRSAuMGlzTZr4sfwadcjA1/6rMsUBF7m/nao+IT9/pGpNIYFBFX3ZzEm3xv2/kZGigzYpG/Z3g9yMdqpjwozh5dkvJtOIlhKxrA6d0bxvs7hIWtpIa/Sm+OLBxX4E4pTxBOqWR/ldCM+Ldg+HWWJ5QVbsoExyxUe6nGHDTjsSWIMWV832y0S/qrTkXNEMING47l/QqvsB861xrSrfE+Ic5OBV6Ri8XSotnEj8X4XeXWvRQPu/L6628hEaE927m9CKC4IpTuvrG7Ho9YRnHqrGGrW9l3TKIvV0TU56SKuHVeNsS7x0+Ogz/SB3QQ9nPdHTrlFi01OTixfN8eDXct3LqIW9yPq3KUcpzmkue8CwWOkYGcI4DBm9wCtzQLEKnd4/uwrtmKkP8dxod4J+XHJkCMkw74nbJUrw9Lx+9+2PyYxmr7tc26ypiL93J8f/GI6ZUZGTK9Xu2jVqGdSNoHsnyxV5tjRSjOsUvo1WEsrLH3+9unx2jcKVrqR2kYc2m5msRkCqESkO0uJEpiC32fTpRyRgXkHoqaUiuZfohvhrqruuUuGU4g7Y5ODMU80COsV9JLetjih1p+KVtfS4sLixYnmbHF5fEZYZTkA9YYd5NbbGyIGmh4rSCdJaGY4yqvQpU3/yovYr83BULKUEhV69SEL0pRwgpzBz/xG6t/N7jLQU9o715U+gTFfJGYdjZRK/n9e1LRLrf+MiWKrHfwOIOqRHbmsDBtbJ9BWcJ8Sp7Hbs3/4U1ZJh9ZEi+lDDe0kiyxJxW9YXDFLSk8p9lXywePOB6M3LUgjpRTZlK8AGP8rFeXefiJPra3OB1EMp2Z35b48xEMP2IMQJGlUEhJK6tAFL1qsqSYWHT28kod2V12wpJIIHVpbSWPYmUnF3eTlEintLvhdJ+7a5wetXeDQsCehaqITXX7Hj95NYfdMnKusNoeSU5QCLzdURj8/v8HVz49VsHBvjVnInj6LE6RH2vDmbgDLjiGOQJbv3Hyod6JnMVNnqxDN8Rch6HUjzkm5OM/4dqotk/JKpOxZ9L4XNxDdsVoE8WBzgmGP7oItioEzeezPIxpLAL/YretPzVR9xm+lo1dgExGq/IyiznvAE6E7SneVRubOXJa2J0gauLCIvoQRCPsWHW8qjm34T6Xjp7y6SFKuXeyZ6p2QtlnUtivFpQW9UdpN7PXleoPV2l8n7PtFBO9rr2m457QjNpKc1ecXUlZQZYPYpbf5nCw/7c/6SqSBEgHNokGbVxjBhcNJJt19YShbvOGDvgUcXdEajLHlm6zj6uIqhGS616+1ftKWDqRGtedMbXv5wBvZCewNzH9lLG6pohzwg6J5ZlVciSFW1kULnpem5Nmjsqv7qtZkNuOFJYv5s/WF6hn9ZMmzgE1CLx9PRwVVLlaKtc59VF9SajRMwhqfHQIBjc7UFJh90X48N8xfpmm6y1R6pXZIsE1Qtw3WHTKebmLClH7Ze66l57rIzrrwOWaOjBzEl4GjMAYPU0y1c24HV5E8Ll85nUJnNYZRVGruInJ3xqfPlvUGQstRtpF1NNxLqnurFOHeIeQZvKS/eJgZf30gh9wzd9cDR8qel9L2s36A+O/QaIAnaH2jSMsePNE5pj2yUGEr2FRqmJhjhqaudI1cR9A1/44nI1GR5XJsfTlMROuoSX9+w5okYt/ootPZQjWgfbKNC9IVH23W9ibCOJANyvZDY8qG8gHPSmIF2FGOl/ihKyAjHAv4z875CF2RhOf19s4B9CmAeFTvAQPlHX9HNrYUaCNB3ofaN/GPCYdZcGrLV5FTIj7d8hIJ5QlIvhxKWBDz8tE769RG0DK68YU29PXWCO4vYdQP2UORRFw5ZL5OG7KmbvUDgv/f+fGqT6MrX4ILCa1vPrXM7MVASAxjJx7OixYcd2z87k9zcW5CQzWW2TcCU7pPnDRMLvmkXY8PvSMAbDUNACMFbmJfDz7mWkBWU+xhnP0PH/l7JXFspmk3cIX+0NCjfgdKU1gTr7/38cD4qYBB5rIOSCOiNxh+auAP3F/GjUPMwQ9U2OwZ+KRiWtB5Jir6yVrqBv8PqrIbfzqCTLlw4vVMkConuBz9Oo8mC8Tx0LhXLBqn4MI2AY/eSgdRbihxtKNvQ+9oqMnmnbDmQc/zzUaBgJstB9MAfmkJhBswMjdLu8eLT4iHj/51ClQQ9fz2mJMIE18dy/35wxhz9xxeiONRImalKornzR0vgPUq3d7coH5rz6CGI795PjxvHDeEiYyguAVkDvUXOvOqnoJhqTMyn2G1z+hSmvlUuKkopgeztOi6TlzfpNPi2GQBVnen7zFBOdqwNiW9Nue89fSagDomLOnqLoEnnhAkkGrHySXggca/+SbQRdxkrQInH9iyPY0d+fHAKEdQHU+dRZMSwWNOgYQ2VtKkSZJIU4u3LzykQ3/3RMgq4SwKzJBib8vwKFGt7caVBvyAMxVbIbpQmNgco+W320GDaHqZ8s772s3gk/sWUKwDkf/kg8sORp0bSER8NPCAuqK38lAVpOwTab4/y5fk2cJjEAsa7twvpSGgRZKXks2D07Yy/RROt/P/muliZLxZAD5QIQkh3xUDdC5Epu/2TCsRQnN3katW2CE/gPI7iRLONvExqMLPZY7io9iUKMeAJ2R0GPgMpZBoXKGWoQCVh9U/55Iu9lU39nMWgRnJwflxM5sqfSpOihgww2VRgSfrC9b2YV/uYwZ7Pd4NEvRV3mvoIB4/0vU3q9UgrVozduUm34AFCzLTbKzoW4KtjQP3s4Ejlo2Pc+E0/Y3o1nJcb0xq8BJ4f6bmBVnyTvOPOyrnJPPKgpHTHSYWhJtqXofbNMHeYGjYxawPJtCUCv8nIvvSJcXAQAz0QJsxZSaUVQ4Y5vM9YaxCF92b2GnoGys8I2jUd8QRk07pzoHYX2NcX7as/kDEF+2PQRmX8Bt+He8ThJ97+i9SPbWjhIoHb687l+V9CgAqFSP4wqmx/STtPYlw/Bs+r+iZhUGQ/cq7WfRT/IswHDKJNvPi/cy8PbLcKDWQOwlNygScnRRWkhwNlsKSQczDEchkQpFaRxlUf6DedZ3VR84I2Ofygv9HuUnTspu+tSqyLr0QO7WNK7Gh3Tb3a4U+UkwAd6OKukzkmMjp4rljepVzRgbFlXta8EEbK8V1pfxPSTrIwVDfQNPFlqN5XCBhvQ819BdT34MrFwI6OpI5qsgbwY006ARfjTNSm6cf80J/UyoH0cDKAc148Jp6zzhsAsq1DrXNrT7aVVr1WGDfp7/Sedkph0ayweCuop0HlvIb1zuiL8Du/GrEAG7OqJclITswXP/F1h2kQB1FvWduuJ1u6m1NzY74eRHVJVCVRWM3rohw4vHh8b5cQirkXKc4V8eqvAB2sGB9jRVsRUKlLVQBdoFMFDF+3zeE0EyR/NhEFDmDOIIbMM2yJHpNMTnp7PRHkWaDLrQc/DmwEWopSYBPb4rP1oftHN6Vt8mUJW5+5+EpZV83URYRrZyS9MMW0mk2BAlYwWHLFVL16jWYg7jIs41dVAgPT/RC9MqSxOaangxlIwKhD7xlRaZ6IHd7pK/Vk86aM8+drbzl/uJZQa9iPRPCYMl4k2eyD+zcsmQIoIBRxunVHyLyNOEKtXe9hb3UHSAXrZt5gSXiT/HJUpyzqUd3izbJN5nz4jQdZEnBb8KkRqaGS/CZbVT/hJJuexa+4KVNy9oM3jkNkH+LCSJaEVPPnqJe8w62kPTgcybaG6nvz50bYFRsQqBK1go31RGtj1t3LOQ95OAh/nJp+BT0uUns+iIDlqaZNRtIa18Th2Qhs6vD/Qv5Ye6e7UYV+UUlvXO1jkHdeXqUY6u1EwJOPmGc8oTfJqHsFIiD423NnkEk30/S9qGKLZgj9ey1aCxDhwC//jDmXIz4m04vx+liErf/5K8+rKkiT6pOyNcwgMPMZbYOcz8yT2/o8agFoJNB08RZXo6EXt3AMNbkWGhR9t2S8yFWM5ixIuAMSD2owoAWjFoZbgcTdEen8DLkWgxtGUFgdjxurG+93wUgQ6U2ToTej+nDv6rsAwiK0eGsYQT3Vt3m05g0KJM0xY1t3LUPLnJKAZNhDS3wKqHUK1mBWNdxShbSRIBtCGw64IH9184IZQl3RWIs9XkzVxA1Tj5zq1x8aNadPkwNf+TWiXk9FqHd+ZcqIjxEPPXp961TuO19YmZe9j11bwd8fJ2gcTcLHRZqcWxIZdnK8D8DKDm6WvAwM76/Q0zaoyHhubbJ9h8zMySWgUk5LPVW+k4XtBdi1CSP/MDYE3L5hO8zFv4bqDnqbYVrWMrKJI8OHMN1BdMqWso2P0TzvxLvcqpWeTaF+OthEDClcjdnj8WxxFiVjNUUz0JoY/wiRZ5L5PUPACEJH9LQQYciSvOZoK5SLi5A5OJKksQoO1VqoUDGvYqWnsdoKrDKluy0av1ZW2JivcyTe19LaqVW07DhQCVS10KMnukFlQNSIysWYv5AMI2QVIBpa3iGKPt31T8NAXJ7KAulKs+6gbLAtzfvfXNdwh524b61aaD03nxdKkVDqpHHsQP3YABrgAahRJzXa82wi1syVIM/O6BJ4JXitN3rUXlI5Ql6vPgYsYE41ZGgFIgC7mAZX1rSuTzzbXxmM1XUx8tooBIf5Y3bctAk5MYd7NtYFco7vBldV2pMGvlXVDxiXCC8tet3GeyRppA9Uga/sY9X8Xp3e3K8ub/KC5Iz3Vwi5l/RZPkaO2WjPpton6VpqglUnvyPU1jDPulSVyTcDry3JJazm8aOLay2E+g8PccKInPw2ZH6UKNNhsZ5KxPLl1LNMm5ycCNzoEe/ZLwOug5fp8A3WRtG7ZHen4syyzSINdS7335pimUn7tvAe+IW9xWBVw3whguGBiBzhKKRfplWHDk3g9//AoeVgp52/IN449rrCnkFCXNkXg51EsY0b5ruHD03q38imezCD9KbW2vZ9nwzaQvwoYJ2o8VQrW328bXBaYBTAiKnf9uiSGXJeuQGpHWeNUVUHRfd1enwapY+l0DvVec4QZ/ioCcY8wYbLkHjpbqbqqRw9ZELSIlxdHoHEwtX2BotnKKrUBfoTjUCBtw1f3a8p0bx7frT0HEcAjL2mEoCpdyQJyo1qFcyNtkYtZsvq3oPTtYlDAuQk4Vbf9ha8sej3xRbQaZDOHUQ84DHp/Q6e18HepERRuhJZrBU3CAMQgRhcnDe1xd10bNvRhBEAQ2Y92NV4fIfYw7K3Gg3LbbAyhNNGZ4BWbNp2R9HUNbtfc2akKCeNhneQvW1LMix2T9FY5UrLjg2+duc2yzAFFxd/SXTZO+PWEnWA8KYErnGK+4Lmva28Y4ReqmXYfs/fw+7tyf9vW6HwvUNM7DMHAmxIo8d6FOjfe2CzKf3eqha9GPxpKT6imuKAXZWFhoUB/NtHNGcbXGY8SG3KWiX3ztycdFuRYWb7/kModOoTQuZk0M/SLrcj7IsexFvlBTZGQGAb1azR9fnL3tE/IXWCd/l9VLiESfWf9O5tEq9kOpk0FExKAFSOKJqjPp3l8Cs24DNDj+nmk61kCBaokMUM3FZIWdr1LRvPPxsvdKwekmGwU7q3Ko1F3gve2YurQysr64G9QK82/BlaCMFBXoOQQMmulXtguBt0eZohVKwzr0uRAFxjXJ28ZtyC86FZHxLDgo90NLax515b7NqdepGa4ftJWaXzuv/POVAzP/qOpwUpJDsGLNjz2/b3MbVDFr1zIoAGp3sloEXa3XHfk1IS8ohsFqbn0HBgR2LDww5wtTJqQtVGA7zgKrY2mei78IloQqm6Rto5Oxqjy1/JckinEUQ0Bt3bdxH2LTZRQvCM+bvQju4xajlNwvwIIb6JovheTknO7KL4MFyiC2HCl7WYKlZR4F4IO6/oeTEbTmsHD6iD9V2JhHKvPadBIEgB7Ql6DjLrXJPqPSYA96eZEHWucg71N2UOkrh4SAyU+kYpQUWNJ18FwQB4hSclQ72u1KnxF83vKQ9hCyYclUc9mYH4LYCPLmGOv1o/q+0sLgus0+h1CBADM6aYXat+xC78qO39YgnQLes6VCHoAHghuTJqEiDOOjWvIuOtM7eaXLQrV3QMmpbm0hy8w1h16s+BbP7hbJJBywC62tUued6R3sLjd2hMSAdNNjFYGoousyqseJvOjPZfmWR5ZwloNEhVvR9D7mRsZi+anFGgkFzwFeHg+2hF7KZIShHkOwtu67D/gJvtHwRfweGldno2WbnL2nVz5IEyEbz9jj8hleg7y6QMyATaIQAqUhGWu50nwMx4YwjdttMY/WthfqN5seCxji0bWjvwWbbl0VXFB2AQkaKWzrAEpiScnyyMOK6ko2v0qJk2PuNLbFVtUzMmDRWgWiEU5baLMnALzeF6O1hamCk9PuB8xgmVZxXhdPgD7khLJFuzNcT7waFmmK3EfNDLLrHGIaQy9d9yBZde+OS/M+iyeGp8deY0+FRVUSM/vurXLRdu/meT/geCUbc/W4q+r+H7uKOiBDJ529ryt2eDjgrZG/RDbVPxR5lFaW7ZBWEGxwx9on3ezztFWuzAzP6wY/n9/iY0l9ne7T+SDZ6/Dn/e9muixuoA2hkJpxLwCIDVSIGEuVutYlHcAZfd5GZiCtNRg/W+BmA0uILU929q4H4ZCbVhIp/zzT2jNke/J045KDo0Jqyp5cmt4Xpwzbc9LjgaMXW5cHLkMy1WVR7qPO935pY2OqV/HsddgZ2F/CD3reE25jSL8yba4ViPtpdszfDvnGI/XWDe6zin7BAmIVQaawCBonnpLEr0gyrwqT6u5XKZcb0691IjtIWuwOCzRslqHWaCoOF2ybtL0CPjIIVS5k5VD8t/K6Fd4xTptiQ7zi6KIG2NzJ+e+H5edGEMUR0uk9/7kq1LWq3FjulslghL0+iPWxGwWVEUwFMW4cEzsGKI9cTTcyUxE6PZ0Wf7u4VrR5dhuwS8UsLKHq/PUcn82g1RnJyJV4qOOyVs3R85SfpEevSGI0czARE3NtyRdnrq9+z16NSmbYUmCQOatNaAO2ZpqHYXZ/H1S/cm45MHd6ZcJRqCcOzXugzpFDW0vbRRtVaY6q1NDj2dBGIqD8c9ag8W7nDQapzCJUjpCriwbebeE75C3u1glYvc/MarCyr0Rc+WbLu0XIN5uQUvHuD7pRHNacsvQaRiHIGjhYl4+y4UeNpglbqzV0pJ9M3Gw3mE9j+aNZ7pK9jAUL7sPdCY5QPfwS/kqQ0Q07UonQeXtmg2En/OHV8CZGLMIjFZU3nuGFOT25/40ivTEj9ofi2bk0pnpIVkXXHU0WM63HlPpODUBsOX9rnC+4Eo28BPuZSbzAB9b+OMwzO1RIua/qF0Xo7QyJUQ0/ocLT9GU5gDT33J+JNsm1CAagsBlT8VT83ZRiyElATd0MxUN19pMVkOt7YKvLh+Dv+o0S8HHXT/lYkMS5xSUX3iwqkGT0rXDkxpRafbiO4+0I26F4LNmDr4FDyqFYbDhLhWYLld9N7bhsRsEtxL6Tq+YN2zM4Xc1cgpV7W9i0B5jEUX5tpWHHEkYn7XSrvkeUET+S4c5f5hvZgHj9B+zJfUekQJij57C2o4G4W5AqsmMubeufuF/Fzr56Hqnbod4cSCkqGUMq5Z1AF/hawSj/3n/pZbzwNqqPzQG4ba/h7xsw2jClIDVZ3r2IW8vNBmed0lfTchctjq91d6ifyzKw9zkWL8WuoCnwIDBWdIGkse9hKRmgLRDyjif1tNSTgcZIBqDoCvRyLzuJanxw2QSw+UxMwc2TMUo2XhgibrUGkxaVJlh5pJ96MImbQCnCc3fI+266oUAhDUbdr9QBrSYP1sm9syLpUwIdNRGfWo+RppktwMPgs/fzqSTmNhl55os7+Fu7yHtkCpUso932aW9m6iB75hioy7N3fF99puYz3tgjSMT0dyAWU4HOEzfFb/lkh4Npj08UtnNP1AIML/n0I/SAh1bPjT6ePQxJoYLBdWuhNczAMDTXdaWFOxxZl3L9r/v8WSthFwrWKhMnbgaAve40fQUl6Ny96FA2LD1WRV70iNfa3tDxnXArAKryQeWXnU0mW9/lO72DaWhxpjb55kclISGWXBsSAZGegHOqHknM81PHemPIJLd/p0QPvwE9BNTt3fBmiN/UR42NEVo5codMdNW82i9CWKrc6fAnxXO1SHVrP+GuNo3tY+CuMDLxoUy49VpR2KrBlSdxRka/MMLC4Up5iFRHA33qcF/Jy3M1VR9pDvrxY/HP2f/fVmWyOd7Mo51uyewATR0wbJgb4DXWNav1YsVo37AOvSMS+XINOOP7e2hb2EqAEyAmMRM"

    invoke-static {p0, v1, v2, p1}, Lc/d/b/a/e/a/eb2;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Lc/d/b/a/e/a/eb2;

    move-result-object p0

    .line 1
    iget-boolean p1, p0, Lc/d/b/a/e/a/eb2;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_2

    const/4 p1, 0x0

    .line 2
    :try_start_1
    sget-object v1, Lc/d/b/a/e/a/w2;->v1:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v1, :cond_0

    :try_start_2
    const-string v1, "4ioREl2wGHUH3L1Ffod4L799Wcu9qX0THPnnrMniz0uOTIixizwJO+JKyjfP+vUT"

    const-string v2, "/fmVllZVlSra7BEtwv3jJDV2EycO3hpoom0fb/ewpTo="

    new-array v3, p1, [Ljava/lang/Class;

    invoke-virtual {p0, v1, v2, v3}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    goto :goto_0

    :catchall_0
    move-exception p0

    goto/16 :goto_1

    :catch_0
    :cond_0
    :goto_0
    const-string v1, "+TO/Mpw5B9Ysegk2ohW075Jqflr1OZ9qfpBhm7dfWn/YVCIrMVqb+Yemq/MJcA7W"

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Landroid/content/Context;

    aput-object v4, v3, p1

    const-string v4, "NFKeWWLJ9pOo7U7UIrMCAjT+FIdaFD6BH0lqisOKm88="

    invoke-virtual {p0, v1, v4, v3}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "gJKllQmV3HaFcbQw4SvdFIyU88o/Iz8QPU88MUHpH/cMRGA4rwBMtKZ7yvGZqe2w"

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Landroid/content/Context;

    aput-object v4, v3, p1

    const-string v4, "IsN4QtI63RUGhEY0OHAj3L5LMiPiIcQy7DUHX11JPsM="

    invoke-virtual {p0, v1, v4, v3}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "ZeSpfjcZpmSP/nSxbdfatBT/f0oxz52MVtHRzi5qeL9M0cEmYANjyCo2GJEqlLAe"

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Landroid/content/Context;

    aput-object v4, v3, p1

    const-string v4, "tHnUzqasuVwaFm4NhdxFyrorWGVbL0dubf0ImCzGdDo="

    invoke-virtual {p0, v1, v4, v3}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "YHD5BirQzdkE5if+sD2r0rfETSZ6WSmQKPdEQd9Qw6mBiMvS/otq/ei5Qd0pjZKF"

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Landroid/content/Context;

    aput-object v4, v3, p1

    const-string v4, "8ms6nYGjyDm7enrrZkVPhrW5D5Aa00lzRuJhbfe4o6Y="

    invoke-virtual {p0, v1, v4, v3}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "WoeYtKNVp7/my2OqLQYdCryScW4WgM03+WxwIpt/QK3TT9c+2OVHLmYil2rjd+c0"

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Landroid/content/Context;

    aput-object v4, v3, p1

    const-string v4, "0sxd8lYhiX7BbEtj6ePh8tETgEGgYhuhPUPRCL6z5Mc="

    invoke-virtual {p0, v1, v4, v3}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "bcFL/fJRu718mghIiNBYOTkzpNdABDIKLmy2PMpeL8rVZds+8PYBgDtD/FOkk+Qn"

    const/4 v3, 0x2

    new-array v4, v3, [Ljava/lang/Class;

    const-class v5, Landroid/content/Context;

    aput-object v5, v4, p1

    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v5, v4, v2

    const-string v6, "KF22wbrdoujVmpgKzzFMNWv1Sgu2BtAcwHlIlcKqeoQ="

    invoke-virtual {p0, v1, v6, v4}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "RzBw9vRSipbuNeBXQk6zOcUPzKaUAlHYEe6HKwHxvOmqaq+lnMrAsjt5uZMfu/9V"

    new-array v4, v2, [Ljava/lang/Class;

    const-class v6, Landroid/content/Context;

    aput-object v6, v4, p1

    const-string v6, "Zp1hLvZBTzC0Kby/AmmZAiomzdB0RWOtOcAG/vZDLOo="

    invoke-virtual {p0, v1, v6, v4}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "bgzWc4NkWh5l+3z+Scn9JRf8tvZKELWsFHxNuoBpVWWDFXQul5MgQvQGjs6ontwq"

    new-array v4, v2, [Ljava/lang/Class;

    const-class v6, Landroid/content/Context;

    aput-object v6, v4, p1

    const-string v6, "9PvGi1I6oPT6py3nE4wN7vzKxRflPFCaGOQk2QIolFM="

    invoke-virtual {p0, v1, v6, v4}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "lfwxCikgKRS/3gKfkoUyNEjZZV5ouOhtUGpQArp1tBL83YvbBjdmOrPbDfk4thOw"

    new-array v4, v3, [Ljava/lang/Class;

    const-class v6, Landroid/view/MotionEvent;

    aput-object v6, v4, p1

    const-class v6, Landroid/util/DisplayMetrics;

    aput-object v6, v4, v2

    const-string v6, "FwADM1OE4wsGtF3KnNBhhswK7xd9YG/+Ecy8O6QJ548="

    invoke-virtual {p0, v1, v6, v4}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "nKRODpQwk1/u0jbg4P+fJm0/O705OvQg3WLfYMM5UGiaOBIXTYIZZbl7bIHI2Uc6"

    new-array v4, v3, [Ljava/lang/Class;

    const-class v6, Landroid/view/MotionEvent;

    aput-object v6, v4, p1

    const-class v6, Landroid/util/DisplayMetrics;

    aput-object v6, v4, v2

    const-string v6, "SndVllQ+BwO2WO6R9COpQrcAJb5R8oYkafQKO4ndcDE="

    invoke-virtual {p0, v1, v6, v4}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "7SROkfIwreMoJDxcBNyShI4+omv0gpC93jAEJAB0Cp1+TJv08W9zzrlitnVlVtyE"

    const-string v4, "PA4PrzgAsNF7Ft84Q9aA2NAVB0ZSrLRUy9kIe99kZ+A="

    new-array v6, p1, [Ljava/lang/Class;

    invoke-virtual {p0, v1, v4, v6}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "bTKtbGas2IMTrNQhtsgH676EZ8f70MR8Btx9V0rnoWs7O2xUsN7xxTrvCp3FFoAI"

    const-string v4, "ZbhNt5TbPIqTtrM8WJ4EO6M5DAjmR8dymOjWsbkjOAo="

    new-array v6, p1, [Ljava/lang/Class;

    invoke-virtual {p0, v1, v4, v6}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "8+rg+aLqDBUXsEel20b1uGHd+3Hh6tGYqqSFB4VvkBhzY7p60G8A1xW9wm+KzchY"

    const-string v4, "BADZ50doZotXAaJSFpMNGG6fbPEzn518zx6cD7Ag4pw="

    new-array v6, p1, [Ljava/lang/Class;

    invoke-virtual {p0, v1, v4, v6}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "2C3NpzH9pjkOAWq06/D6hXDvdYy6+YP5xU7Zrx2osn3UFWE9mdEFjb377efmMLAD"

    const-string v4, "ivi0cl9FZyor0X5V8aZiXwHM2tI0wjAgN38MpUIbEM4="

    new-array v6, p1, [Ljava/lang/Class;

    invoke-virtual {p0, v1, v4, v6}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "G/D4j/d44p7YYYTTjwAmFmC4Lv6aW8ehDg3SGCOAXIgLTOBs7f36PiGiqG2jmrtI"

    const-string v4, "DHRu15FeABNs0IYGHmt2Nx2Uj9S2iXjSH+gmOisUqjk="

    new-array v6, p1, [Ljava/lang/Class;

    invoke-virtual {p0, v1, v4, v6}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "8JPLxd6tu5Dxk7YQhy6pLrdJ7U48mCx3YXYAkcTAyGWIr2n9hVx/0TuNBFV24pk7"

    const-string v4, "IbJINjbVMz+E56QiNgMBx5ozLgoLc9CMce2MxwCvlI4="

    new-array v6, p1, [Ljava/lang/Class;

    invoke-virtual {p0, v1, v4, v6}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "fM+2CHmQ9w/8Zfq//jQXibLXoZEfFKuuxfO+/CXvUvI5oWQeLhPgA4FeAXGut4Yd"

    new-array v4, v3, [Ljava/lang/Class;

    const-class v6, Landroid/content/Context;

    aput-object v6, v4, p1

    aput-object v5, v4, v2

    const-string v6, "NrkBarwcVBd/q/A0vftixkZykO/w4h/WpommgyrFhAI="

    invoke-virtual {p0, v1, v6, v4}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "onh/v42MEDg+hpR8jTVSmR0U4e33Tfr/8wfuUE8r8BbW/u5tV6JhAheS3O6Nnuwo"

    new-array v4, v2, [Ljava/lang/Class;

    const-class v6, [Ljava/lang/StackTraceElement;

    aput-object v6, v4, p1

    const-string v6, "tz6CxNASyu594z8vikgJfY85KDDIBG4d4PGw5QUXn1I="

    invoke-virtual {p0, v1, v6, v4}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "aEuDRglPx7LSdp6k/3JXxxn1/3MYff/tV8SgkQMoGR3frSx/m+sUUCft422qLNsR"

    const/4 v4, 0x3

    new-array v6, v4, [Ljava/lang/Class;

    const-class v7, Landroid/view/View;

    aput-object v7, v6, p1

    const-class v7, Landroid/util/DisplayMetrics;

    aput-object v7, v6, v2

    aput-object v5, v6, v3

    const-string v7, "MrccU4540rAa+pVONM0wRbj04+6sIY87FG+DhugCBxE="

    invoke-virtual {p0, v1, v7, v6}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "yDUOEOd3qLo5ZpKjCYEOj8+U14MvGaP5ELj9yMB433gvepEHK9ar+gaRAmAXdj2V"

    new-array v6, v3, [Ljava/lang/Class;

    const-class v7, Landroid/content/Context;

    aput-object v7, v6, p1

    aput-object v5, v6, v2

    const-string v7, "09eRUZdqb759OOWjinfRK6uvvd7/10EvxFxPpHHu4uM="

    invoke-virtual {p0, v1, v7, v6}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "7mdpcltNaXXo8PfCdJoZshDRPEbPZzmjvlXGv7n3Rk3Lhd78nQfgxvBjm8VI5YqG"

    new-array v4, v4, [Ljava/lang/Class;

    const-class v6, Landroid/view/View;

    aput-object v6, v4, p1

    const-class v6, Landroid/app/Activity;

    aput-object v6, v4, v2

    aput-object v5, v4, v3

    const-string v3, "LFWc43IQVhg6kajraXYrztUvi4AV9mJ/POEfBDCkHX4="

    invoke-virtual {p0, v1, v3, v4}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    const-string v1, "X8RYSukUkiBBA37qo0y73zQXgnKdpbx8hnbQrO584FUp1d/0eyzlUR7R2ZVJY2yw"

    new-array v3, v2, [Ljava/lang/Class;

    sget-object v4, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    aput-object v4, v3, p1

    const-string v4, "FOxGvlJRk5yfyuD6ZKFJF4/qY6F6C/jDGa7kLWOWJOI="

    invoke-virtual {p0, v1, v4, v3}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    sget-object v1, Lc/d/b/a/e/a/w2;->A1:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz v1, :cond_1

    :try_start_4
    const-string v1, "vXDw7mi7++/werQkXoyQkiddmcKSHn4wEPU8PyTnTBKJmFSkoENA1vNHansCZXf1"

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Landroid/content/Context;

    aput-object v4, v3, p1

    const-string v4, "Esmj3T0OuqrkXXWgXbOxi9xelHBIVARoM2JAbDgAT8M="

    invoke-virtual {p0, v1, v4, v3}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    :catch_1
    :cond_1
    const-string v1, "uCErn1apJBfRh2iovPj3L9wgOqsjkPIPk0ayI74Wy9xNH9CyrbkV4lnWRd6Hc5PV"

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Landroid/content/Context;

    aput-object v4, v3, p1

    const-string v4, "u5rvt1ppUTOXVpFKEQThg3fX6UggEWdcGs+bsG9WDTM="

    invoke-virtual {p0, v1, v4, v3}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    sget-object v1, Lc/d/b/a/e/a/w2;->B1:Lc/d/b/a/e/a/o2;

    .line 7
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1
    :try_end_5
    .catch Ljava/lang/IllegalStateException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    if-eqz v1, :cond_2

    :try_start_6
    const-string v1, "0QGjuCbUWIZkN3tG+CI717rLmhJLlYCwyhyOwbggAipaCtLtcObh5WHG/hPEVthQ"

    new-array v2, v2, [Ljava/lang/Class;

    const-class v3, Landroid/content/Context;

    aput-object v3, v2, p1

    const-string p1, "MPfbeX0zPTuqt3ds7an3S8V3GJD0pTLwQU6iNA3ad6g="

    invoke-virtual {p0, v1, p1, v2}, Lc/d/b/a/e/a/eb2;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    :catch_2
    :cond_2
    sput-object p0, Lc/d/b/a/e/a/z82;->u:Lc/d/b/a/e/a/eb2;

    :cond_3
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    throw p0

    :cond_4
    :goto_2
    sget-object p0, Lc/d/b/a/e/a/z82;->u:Lc/d/b/a/e/a/eb2;

    return-object p0
.end method

.method public static m(Lc/d/b/a/e/a/eb2;Landroid/view/MotionEvent;Landroid/util/DisplayMetrics;)Lc/d/b/a/e/a/fb2;
    .locals 3

    const-string v0, "lfwxCikgKRS/3gKfkoUyNEjZZV5ouOhtUGpQArp1tBL83YvbBjdmOrPbDfk4thOw"

    const-string v1, "FwADM1OE4wsGtF3KnNBhhswK7xd9YG/+Ecy8O6QJ548="

    invoke-virtual {p0, v0, v1}, Lc/d/b/a/e/a/eb2;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object p0

    if-eqz p0, :cond_0

    if-eqz p1, :cond_0

    :try_start_0
    new-instance v0, Lc/d/b/a/e/a/fb2;

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p1, v1, v2

    const/4 p1, 0x1

    aput-object p2, v1, p1

    const/4 p1, 0x0

    invoke-virtual {p0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/fb2;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    :goto_0
    new-instance p1, Lc/d/b/a/e/a/ua2;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/ua2;-><init>(Ljava/lang/Throwable;)V

    throw p1

    :cond_0
    new-instance p0, Lc/d/b/a/e/a/ua2;

    invoke-direct {p0}, Lc/d/b/a/e/a/ua2;-><init>()V

    throw p0
.end method

.method public static final p(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/concurrent/Callable<",
            "Ljava/lang/Void;",
            ">;>;)V"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/z82;->u:Lc/d/b/a/e/a/eb2;

    if-nez v0, :cond_0

    return-void

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/z82;->u:Lc/d/b/a/e/a/eb2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/eb2;->b:Ljava/util/concurrent/ExecutorService;

    if-nez v0, :cond_1

    return-void

    .line 2
    :cond_1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    :try_start_0
    sget-object v1, Lc/d/b/a/e/a/w2;->p1:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-interface {v0, p0, v1, v2, v3}, Ljava/util/concurrent/ExecutorService;->invokeAll(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    sget-object v0, Lc/d/b/a/e/a/ea2;->D:Ljava/lang/String;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    .line 5
    sget v3, Lc/d/b/a/e/a/gb2;->a:I

    new-instance v3, Ljava/io/StringWriter;

    invoke-direct {v3}, Ljava/io/StringWriter;-><init>()V

    new-instance v4, Ljava/io/PrintWriter;

    invoke-direct {v4, v3}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 6
    sget-object v5, Lc/d/b/a/e/a/e32;->a:Lc/d/b/a/e/a/y22;

    invoke-virtual {v5, p0, v4}, Lc/d/b/a/e/a/y22;->c(Ljava/lang/Throwable;Ljava/io/PrintWriter;)V

    .line 7
    invoke-virtual {v3}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p0

    aput-object p0, v1, v2

    const-string p0, "class methods got exception: %s"

    .line 8
    invoke-static {p0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    return-void
.end method

.method public static q(I)Z
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ne p0, v1, :cond_0

    :try_start_0
    sget-object p0, Lc/d/b/a/e/a/w2;->h1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, p0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p0, :cond_0

    return v1

    :catch_0
    :cond_0
    return v0
.end method


# virtual methods
.method public final b(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;
    .locals 9

    iget v0, p0, Lc/d/b/a/e/a/ea2;->y:I

    invoke-static {v0}, Lc/d/b/a/e/a/ea2;->q(I)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/ea2;->A:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lc/d/b/a/e/a/ba2;

    invoke-direct {v1, p1, p2, p3, p4}, Lc/d/b/a/e/a/ba2;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/view/View;Landroid/app/Activity;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    :cond_0
    const/4 v5, 0x3

    const/4 v8, 0x0

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v6, p3

    move-object v7, p4

    .line 1
    invoke-virtual/range {v2 .. v8}, Lc/d/b/a/e/a/z82;->i(Landroid/content/Context;Ljava/lang/String;ILandroid/view/View;Landroid/app/Activity;[B)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final c(Landroid/content/Context;)Ljava/lang/String;
    .locals 8

    iget v0, p0, Lc/d/b/a/e/a/ea2;->y:I

    invoke-static {v0}, Lc/d/b/a/e/a/ea2;->q(I)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/ea2;->A:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lc/d/b/a/e/a/y92;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/y92;-><init>(Landroid/content/Context;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    .line 1
    :cond_0
    sget v0, Lc/d/b/a/e/a/gb2;->a:I

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-ne v0, v1, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    .line 2
    invoke-virtual/range {v1 .. v7}, Lc/d/b/a/e/a/z82;->i(Landroid/content/Context;Ljava/lang/String;ILandroid/view/View;Landroid/app/Activity;[B)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "The caller must not be called from the UI thread."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final d(III)V
    .locals 19

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    iget v4, v0, Lc/d/b/a/e/a/ea2;->y:I

    invoke-static {v4}, Lc/d/b/a/e/a/ea2;->q(I)Z

    move-result v4

    if-eqz v4, :cond_0

    sget-object v4, Lc/d/b/a/e/a/ea2;->A:Ljava/util/concurrent/ExecutorService;

    new-instance v5, Lc/d/b/a/e/a/da2;

    invoke-direct {v5, v3, v1, v2}, Lc/d/b/a/e/a/da2;-><init>(III)V

    invoke-interface {v4, v5}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    .line 1
    :cond_0
    iget-object v4, v0, Lc/d/b/a/e/a/z82;->b:Landroid/view/MotionEvent;

    if-eqz v4, :cond_2

    sget-object v4, Lc/d/b/a/e/a/w2;->m1:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v5, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual/range {p0 .. p0}, Lc/d/b/a/e/a/z82;->h()V

    goto :goto_0

    :cond_1
    iget-object v4, v0, Lc/d/b/a/e/a/z82;->b:Landroid/view/MotionEvent;

    invoke-virtual {v4}, Landroid/view/MotionEvent;->recycle()V

    :cond_2
    :goto_0
    iget-object v4, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    if-eqz v4, :cond_3

    const-wide/16 v5, 0x0

    int-to-long v7, v3

    const/4 v9, 0x1

    int-to-float v1, v1

    iget v3, v4, Landroid/util/DisplayMetrics;->density:F

    mul-float v10, v1, v3

    int-to-float v1, v2

    mul-float v11, v1, v3

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v5 .. v18}, Landroid/view/MotionEvent;->obtain(JJIFFFFIFFII)Landroid/view/MotionEvent;

    move-result-object v1

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    :goto_1
    iput-object v1, v0, Lc/d/b/a/e/a/z82;->b:Landroid/view/MotionEvent;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lc/d/b/a/e/a/z82;->s:Z

    return-void
.end method

.method public final e(Landroid/view/View;)V
    .locals 3

    sget-object v0, Lc/d/b/a/e/a/w2;->s1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ea2;->x:Lc/d/b/a/e/a/kb2;

    if-nez v0, :cond_1

    sget-object v0, Lc/d/b/a/e/a/z82;->u:Lc/d/b/a/e/a/eb2;

    new-instance v1, Lc/d/b/a/e/a/kb2;

    iget-object v2, v0, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/eb2;->q:Lc/d/b/a/e/a/wa2;

    .line 4
    invoke-direct {v1, v2, v0}, Lc/d/b/a/e/a/kb2;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/wa2;)V

    iput-object v1, p0, Lc/d/b/a/e/a/ea2;->x:Lc/d/b/a/e/a/kb2;

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/ea2;->x:Lc/d/b/a/e/a/kb2;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/kb2;->a(Landroid/view/View;)V

    return-void
.end method

.method public final f(Landroid/content/Context;Landroid/view/View;Landroid/app/Activity;)Ljava/lang/String;
    .locals 8

    iget p3, p0, Lc/d/b/a/e/a/ea2;->y:I

    invoke-static {p3}, Lc/d/b/a/e/a/ea2;->q(I)Z

    move-result p3

    if-eqz p3, :cond_0

    sget-object p3, Lc/d/b/a/e/a/ea2;->A:Ljava/util/concurrent/ExecutorService;

    new-instance v0, Lc/d/b/a/e/a/aa2;

    invoke-direct {v0, p1, p2}, Lc/d/b/a/e/a/aa2;-><init>(Landroid/content/Context;Landroid/view/View;)V

    invoke-interface {p3, v0}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    :cond_0
    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v5, p2

    .line 1
    invoke-virtual/range {v1 .. v7}, Lc/d/b/a/e/a/z82;->i(Landroid/content/Context;Ljava/lang/String;ILandroid/view/View;Landroid/app/Activity;[B)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final g(Landroid/view/MotionEvent;)V
    .locals 13

    iget v0, p0, Lc/d/b/a/e/a/ea2;->y:I

    invoke-static {v0}, Lc/d/b/a/e/a/ea2;->q(I)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/ea2;->A:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lc/d/b/a/e/a/ca2;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/ca2;-><init>(Landroid/view/MotionEvent;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    .line 1
    :cond_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/z82;->r:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/z82;->h()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/z82;->r:Z

    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_3

    if-eq v0, v2, :cond_2

    if-eq v0, v1, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    float-to-double v3, v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v0

    float-to-double v5, v0

    iget-wide v7, p0, Lc/d/b/a/e/a/z82;->l:D

    sub-double v7, v3, v7

    iget-wide v9, p0, Lc/d/b/a/e/a/z82;->m:D

    sub-double v9, v5, v9

    iget-wide v11, p0, Lc/d/b/a/e/a/z82;->k:D

    mul-double/2addr v7, v7

    mul-double/2addr v9, v9

    add-double/2addr v9, v7

    invoke-static {v9, v10}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v7

    add-double/2addr v7, v11

    iput-wide v7, p0, Lc/d/b/a/e/a/z82;->k:D

    iput-wide v3, p0, Lc/d/b/a/e/a/z82;->l:D

    iput-wide v5, p0, Lc/d/b/a/e/a/z82;->m:D

    goto :goto_0

    :cond_3
    const-wide/16 v3, 0x0

    iput-wide v3, p0, Lc/d/b/a/e/a/z82;->k:D

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    float-to-double v3, v0

    iput-wide v3, p0, Lc/d/b/a/e/a/z82;->l:D

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v0

    float-to-double v3, v0

    iput-wide v3, p0, Lc/d/b/a/e/a/z82;->m:D

    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const-wide/16 v3, 0x1

    if-eqz v0, :cond_9

    if-eq v0, v2, :cond_7

    if-eq v0, v1, :cond_5

    const/4 p1, 0x3

    if-eq v0, p1, :cond_4

    goto/16 :goto_1

    :cond_4
    iget-wide v0, p0, Lc/d/b/a/e/a/z82;->g:J

    add-long/2addr v0, v3

    iput-wide v0, p0, Lc/d/b/a/e/a/z82;->g:J

    goto/16 :goto_1

    :cond_5
    iget-wide v0, p0, Lc/d/b/a/e/a/z82;->e:J

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getHistorySize()I

    move-result v3

    add-int/2addr v3, v2

    int-to-long v3, v3

    add-long/2addr v0, v3

    iput-wide v0, p0, Lc/d/b/a/e/a/z82;->e:J

    :try_start_0
    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/ea2;->j(Landroid/view/MotionEvent;)Lc/d/b/a/e/a/fb2;

    move-result-object p1

    iget-object v0, p1, Lc/d/b/a/e/a/fb2;->e:Ljava/lang/Long;

    if-eqz v0, :cond_6

    iget-object v1, p1, Lc/d/b/a/e/a/fb2;->h:Ljava/lang/Long;

    if-eqz v1, :cond_6

    iget-wide v3, p0, Lc/d/b/a/e/a/z82;->i:J

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    iget-object v5, p1, Lc/d/b/a/e/a/fb2;->h:Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    add-long/2addr v0, v5

    add-long/2addr v0, v3

    iput-wide v0, p0, Lc/d/b/a/e/a/z82;->i:J

    :cond_6
    iget-object v0, p0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    if-eqz v0, :cond_a

    iget-object v0, p1, Lc/d/b/a/e/a/fb2;->f:Ljava/lang/Long;

    if-eqz v0, :cond_a

    iget-object v1, p1, Lc/d/b/a/e/a/fb2;->i:Ljava/lang/Long;

    if-eqz v1, :cond_a

    iget-wide v3, p0, Lc/d/b/a/e/a/z82;->j:J

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    iget-object p1, p1, Lc/d/b/a/e/a/fb2;->i:Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    add-long/2addr v0, v5

    add-long/2addr v0, v3

    iput-wide v0, p0, Lc/d/b/a/e/a/z82;->j:J
    :try_end_0
    .catch Lc/d/b/a/e/a/ua2; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_7
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object p1

    iput-object p1, p0, Lc/d/b/a/e/a/z82;->b:Landroid/view/MotionEvent;

    iget-object v0, p0, Lc/d/b/a/e/a/z82;->c:Ljava/util/LinkedList;

    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lc/d/b/a/e/a/z82;->c:Ljava/util/LinkedList;

    invoke-virtual {p1}, Ljava/util/LinkedList;->size()I

    move-result p1

    const/4 v0, 0x6

    if-le p1, v0, :cond_8

    iget-object p1, p0, Lc/d/b/a/e/a/z82;->c:Ljava/util/LinkedList;

    invoke-virtual {p1}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/MotionEvent;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    :cond_8
    iget-wide v0, p0, Lc/d/b/a/e/a/z82;->f:J

    add-long/2addr v0, v3

    iput-wide v0, p0, Lc/d/b/a/e/a/z82;->f:J

    :try_start_1
    new-instance p1, Ljava/lang/Throwable;

    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p1

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/ea2;->k([Ljava/lang/StackTraceElement;)J

    move-result-wide v0

    iput-wide v0, p0, Lc/d/b/a/e/a/z82;->h:J
    :try_end_1
    .catch Lc/d/b/a/e/a/ua2; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :cond_9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/z82;->n:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/z82;->o:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/z82;->p:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/z82;->q:F

    iget-wide v0, p0, Lc/d/b/a/e/a/z82;->d:J

    add-long/2addr v0, v3

    iput-wide v0, p0, Lc/d/b/a/e/a/z82;->d:J

    :catch_0
    :cond_a
    :goto_1
    iput-boolean v2, p0, Lc/d/b/a/e/a/z82;->s:Z

    return-void
.end method

.method public final j(Landroid/view/MotionEvent;)Lc/d/b/a/e/a/fb2;
    .locals 4

    sget-object v0, Lc/d/b/a/e/a/z82;->u:Lc/d/b/a/e/a/eb2;

    const-string v1, "nKRODpQwk1/u0jbg4P+fJm0/O705OvQg3WLfYMM5UGiaOBIXTYIZZbl7bIHI2Uc6"

    const-string v2, "SndVllQ+BwO2WO6R9COpQrcAJb5R8oYkafQKO4ndcDE="

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/eb2;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    :try_start_0
    new-instance v1, Lc/d/b/a/e/a/fb2;

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const/4 p1, 0x1

    iget-object v3, p0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    aput-object v3, v2, p1

    const/4 p1, 0x0

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/fb2;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    :goto_0
    new-instance v0, Lc/d/b/a/e/a/ua2;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/ua2;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_0
    new-instance p1, Lc/d/b/a/e/a/ua2;

    invoke-direct {p1}, Lc/d/b/a/e/a/ua2;-><init>()V

    throw p1
.end method

.method public final k([Ljava/lang/StackTraceElement;)J
    .locals 4

    sget-object v0, Lc/d/b/a/e/a/z82;->u:Lc/d/b/a/e/a/eb2;

    const-string v1, "onh/v42MEDg+hpR8jTVSmR0U4e33Tfr/8wfuUE8r8BbW/u5tV6JhAheS3O6Nnuwo"

    const-string v2, "tz6CxNASyu594z8vikgJfY85KDDIBG4d4PGw5QUXn1I="

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/eb2;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    move-result-object v0

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    :try_start_0
    new-instance v1, Lc/d/b/a/e/a/va2;

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const/4 p1, 0x0

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/va2;-><init>(Ljava/lang/String;)V

    iget-object p1, v1, Lc/d/b/a/e/a/va2;->b:Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    return-wide v0

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    :goto_0
    new-instance v0, Lc/d/b/a/e/a/ua2;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/ua2;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_0
    new-instance p1, Lc/d/b/a/e/a/ua2;

    invoke-direct {p1}, Lc/d/b/a/e/a/ua2;-><init>()V

    throw p1
.end method

.method public n(Lc/d/b/a/e/a/eb2;Landroid/content/Context;Lc/d/b/a/e/a/xl0;Lc/d/b/a/e/a/xc0;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/eb2;",
            "Landroid/content/Context;",
            "Lc/d/b/a/e/a/xl0;",
            "Lc/d/b/a/e/a/xc0;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/concurrent/Callable<",
            "Ljava/lang/Void;",
            ">;>;"
        }
    .end annotation

    invoke-virtual {p1}, Lc/d/b/a/e/a/eb2;->d()I

    move-result p4

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 1
    iget-boolean v0, p1, Lc/d/b/a/e/a/eb2;->p:Z

    if-nez v0, :cond_0

    const/16 p1, 0x4000

    int-to-long p1, p1

    .line 2
    invoke-virtual {p3, p1, p2}, Lc/d/b/a/e/a/xl0;->o(J)Lc/d/b/a/e/a/xl0;

    return-object v6

    :cond_0
    new-instance v0, Lc/d/b/a/e/a/ob2;

    invoke-direct {v0, p1, p3, p4, p2}, Lc/d/b/a/e/a/ob2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;ILandroid/content/Context;)V

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v7, Lc/d/b/a/e/a/rb2;

    sget-wide v3, Lc/d/b/a/e/a/ea2;->F:J

    move-object v0, v7

    move-object v1, p1

    move-object v2, p3

    move v5, p4

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/a/rb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;JI)V

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Lc/d/b/a/e/a/yb2;

    invoke-direct {v0, p1, p3, p4}, Lc/d/b/a/e/a/yb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Lc/d/b/a/e/a/bc2;

    invoke-direct {v0, p1, p3, p4}, Lc/d/b/a/e/a/bc2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Lc/d/b/a/e/a/gc2;

    invoke-direct {v0, p1, p3, p4}, Lc/d/b/a/e/a/gc2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Lc/d/b/a/e/a/nb2;

    invoke-direct {v0, p1, p3, p4, p2}, Lc/d/b/a/e/a/nb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;ILandroid/content/Context;)V

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p2, Lc/d/b/a/e/a/pb2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/pb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p2, Lc/d/b/a/e/a/xb2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/xb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p2, Lc/d/b/a/e/a/zb2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/zb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p2, Lc/d/b/a/e/a/qb2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/qb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p2, Lc/d/b/a/e/a/ub2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/ub2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p2, Lc/d/b/a/e/a/hc2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/hc2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p2, Lc/d/b/a/e/a/mb2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/mb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p2, Lc/d/b/a/e/a/ec2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/ec2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance p2, Lc/d/b/a/e/a/cc2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/cc2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object p2, Lc/d/b/a/e/a/w2;->B1:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v0, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v1, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_1

    new-instance p2, Lc/d/b/a/e/a/wb2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/wb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    sget-object p2, Lc/d/b/a/e/a/w2;->A1:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v0, v0, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v0, p2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_2

    new-instance p2, Lc/d/b/a/e/a/ac2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/ac2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    new-instance p2, Lc/d/b/a/e/a/vb2;

    invoke-direct {p2, p1, p3, p4}, Lc/d/b/a/e/a/vb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v6
.end method

.method public final o(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;Landroid/view/View;Landroid/app/Activity;Z)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    .line 1
    sget-object v1, Lc/d/b/a/e/a/za1;->d:Lc/d/b/a/e/a/za1;

    sget-object v2, Lc/d/b/a/e/a/za1;->c:Lc/d/b/a/e/a/za1;

    iget-boolean v3, v7, Lc/d/b/a/e/a/eb2;->p:Z

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-nez v3, :cond_0

    const/16 v1, 0x4000

    int-to-long v1, v1

    .line 2
    invoke-virtual {v8, v1, v2}, Lc/d/b/a/e/a/xl0;->o(J)Lc/d/b/a/e/a/xl0;

    new-array v1, v4, [Ljava/util/concurrent/Callable;

    new-instance v2, Lc/d/b/a/e/a/tb2;

    invoke-direct {v2, v7, v8}, Lc/d/b/a/e/a/tb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;)V

    aput-object v2, v1, v5

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto/16 :goto_8

    :cond_0
    :try_start_0
    iget-object v3, v0, Lc/d/b/a/e/a/z82;->b:Landroid/view/MotionEvent;

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    invoke-static {v7, v3, v6}, Lc/d/b/a/e/a/ea2;->m(Lc/d/b/a/e/a/eb2;Landroid/view/MotionEvent;Landroid/util/DisplayMetrics;)Lc/d/b/a/e/a/fb2;

    move-result-object v3

    iget-object v6, v3, Lc/d/b/a/e/a/fb2;->b:Ljava/lang/Long;

    if-eqz v6, :cond_2

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    .line 3
    iget-boolean v6, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_1

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v6, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/w01;

    invoke-static {v6, v9, v10}, Lc/d/b/a/e/a/w01;->B0(Lc/d/b/a/e/a/w01;J)V

    .line 4
    :cond_2
    iget-object v6, v3, Lc/d/b/a/e/a/fb2;->c:Ljava/lang/Long;

    if-eqz v6, :cond_4

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    .line 5
    iget-boolean v6, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_3

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object v6, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/w01;

    invoke-static {v6, v9, v10}, Lc/d/b/a/e/a/w01;->C0(Lc/d/b/a/e/a/w01;J)V

    .line 6
    :cond_4
    iget-object v6, v3, Lc/d/b/a/e/a/fb2;->d:Ljava/lang/Long;

    if-eqz v6, :cond_6

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    .line 7
    iget-boolean v6, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_5

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_5
    iget-object v6, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/w01;

    invoke-static {v6, v9, v10}, Lc/d/b/a/e/a/w01;->D0(Lc/d/b/a/e/a/w01;J)V

    .line 8
    :cond_6
    iget-boolean v6, v0, Lc/d/b/a/e/a/z82;->s:Z

    if-eqz v6, :cond_a

    iget-object v6, v3, Lc/d/b/a/e/a/fb2;->e:Ljava/lang/Long;

    if-eqz v6, :cond_8

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    .line 9
    iget-boolean v6, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_7

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_7
    iget-object v6, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/w01;

    invoke-static {v6, v9, v10}, Lc/d/b/a/e/a/w01;->C(Lc/d/b/a/e/a/w01;J)V

    .line 10
    :cond_8
    iget-object v3, v3, Lc/d/b/a/e/a/fb2;->f:Ljava/lang/Long;

    if-eqz v3, :cond_a

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    .line 11
    iget-boolean v3, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_9

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_9
    iget-object v3, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/w01;

    invoke-static {v3, v9, v10}, Lc/d/b/a/e/a/w01;->D(Lc/d/b/a/e/a/w01;J)V
    :try_end_0
    .catch Lc/d/b/a/e/a/ua2; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    :catch_0
    :cond_a
    invoke-static {}, Lc/d/b/a/e/a/wx0;->v()Lc/d/b/a/e/a/xw0;

    move-result-object v3

    iget-wide v9, v0, Lc/d/b/a/e/a/z82;->d:J

    const-wide/16 v11, 0x0

    cmp-long v6, v9, v11

    const/4 v9, 0x0

    if-lez v6, :cond_14

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    .line 13
    sget v10, Lc/d/b/a/e/a/gb2;->a:I

    if-eqz v6, :cond_b

    iget v10, v6, Landroid/util/DisplayMetrics;->density:F

    cmpl-float v10, v10, v9

    if-eqz v10, :cond_b

    move v10, v4

    goto :goto_0

    :cond_b
    move v10, v5

    :goto_0
    if-eqz v10, :cond_14

    .line 14
    iget-wide v13, v0, Lc/d/b/a/e/a/z82;->k:D

    invoke-static {v13, v14, v6}, Lc/d/b/a/e/a/gb2;->b(DLandroid/util/DisplayMetrics;)J

    move-result-wide v13

    .line 15
    iget-boolean v6, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_c

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_c
    iget-object v6, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wx0;

    invoke-static {v6, v13, v14}, Lc/d/b/a/e/a/wx0;->L(Lc/d/b/a/e/a/wx0;J)V

    .line 16
    iget v6, v0, Lc/d/b/a/e/a/z82;->p:F

    iget v10, v0, Lc/d/b/a/e/a/z82;->n:F

    sub-float/2addr v6, v10

    float-to-double v13, v6

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    invoke-static {v13, v14, v6}, Lc/d/b/a/e/a/gb2;->b(DLandroid/util/DisplayMetrics;)J

    move-result-wide v13

    .line 17
    iget-boolean v6, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_d

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_d
    iget-object v6, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wx0;

    invoke-static {v6, v13, v14}, Lc/d/b/a/e/a/wx0;->M(Lc/d/b/a/e/a/wx0;J)V

    .line 18
    iget v6, v0, Lc/d/b/a/e/a/z82;->q:F

    iget v10, v0, Lc/d/b/a/e/a/z82;->o:F

    sub-float/2addr v6, v10

    float-to-double v13, v6

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    invoke-static {v13, v14, v6}, Lc/d/b/a/e/a/gb2;->b(DLandroid/util/DisplayMetrics;)J

    move-result-wide v13

    .line 19
    iget-boolean v6, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_e

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_e
    iget-object v6, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wx0;

    invoke-static {v6, v13, v14}, Lc/d/b/a/e/a/wx0;->N(Lc/d/b/a/e/a/wx0;J)V

    .line 20
    iget v6, v0, Lc/d/b/a/e/a/z82;->n:F

    float-to-double v13, v6

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    invoke-static {v13, v14, v6}, Lc/d/b/a/e/a/gb2;->b(DLandroid/util/DisplayMetrics;)J

    move-result-wide v13

    .line 21
    iget-boolean v6, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_f

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_f
    iget-object v6, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wx0;

    invoke-static {v6, v13, v14}, Lc/d/b/a/e/a/wx0;->Q(Lc/d/b/a/e/a/wx0;J)V

    .line 22
    iget v6, v0, Lc/d/b/a/e/a/z82;->o:F

    float-to-double v13, v6

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    invoke-static {v13, v14, v6}, Lc/d/b/a/e/a/gb2;->b(DLandroid/util/DisplayMetrics;)J

    move-result-wide v13

    .line 23
    iget-boolean v6, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_10

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_10
    iget-object v6, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wx0;

    invoke-static {v6, v13, v14}, Lc/d/b/a/e/a/wx0;->R(Lc/d/b/a/e/a/wx0;J)V

    .line 24
    iget-boolean v6, v0, Lc/d/b/a/e/a/z82;->s:Z

    if-eqz v6, :cond_14

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->b:Landroid/view/MotionEvent;

    if-eqz v6, :cond_14

    iget v10, v0, Lc/d/b/a/e/a/z82;->n:F

    iget v13, v0, Lc/d/b/a/e/a/z82;->p:F

    sub-float/2addr v10, v13

    invoke-virtual {v6}, Landroid/view/MotionEvent;->getRawX()F

    move-result v6

    add-float/2addr v6, v10

    iget-object v10, v0, Lc/d/b/a/e/a/z82;->b:Landroid/view/MotionEvent;

    invoke-virtual {v10}, Landroid/view/MotionEvent;->getX()F

    move-result v10

    sub-float/2addr v6, v10

    float-to-double v13, v6

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    invoke-static {v13, v14, v6}, Lc/d/b/a/e/a/gb2;->b(DLandroid/util/DisplayMetrics;)J

    move-result-wide v13

    cmp-long v6, v13, v11

    if-eqz v6, :cond_12

    .line 25
    iget-boolean v6, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_11

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_11
    iget-object v6, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wx0;

    invoke-static {v6, v13, v14}, Lc/d/b/a/e/a/wx0;->O(Lc/d/b/a/e/a/wx0;J)V

    .line 26
    :cond_12
    iget v6, v0, Lc/d/b/a/e/a/z82;->o:F

    iget v10, v0, Lc/d/b/a/e/a/z82;->q:F

    sub-float/2addr v6, v10

    iget-object v10, v0, Lc/d/b/a/e/a/z82;->b:Landroid/view/MotionEvent;

    invoke-virtual {v10}, Landroid/view/MotionEvent;->getRawY()F

    move-result v10

    add-float/2addr v10, v6

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->b:Landroid/view/MotionEvent;

    invoke-virtual {v6}, Landroid/view/MotionEvent;->getY()F

    move-result v6

    sub-float/2addr v10, v6

    float-to-double v13, v10

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    invoke-static {v13, v14, v6}, Lc/d/b/a/e/a/gb2;->b(DLandroid/util/DisplayMetrics;)J

    move-result-wide v13

    cmp-long v6, v13, v11

    if-eqz v6, :cond_14

    .line 27
    iget-boolean v6, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_13

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_13
    iget-object v6, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wx0;

    invoke-static {v6, v13, v14}, Lc/d/b/a/e/a/wx0;->P(Lc/d/b/a/e/a/wx0;J)V

    .line 28
    :cond_14
    :try_start_1
    iget-object v6, v0, Lc/d/b/a/e/a/z82;->b:Landroid/view/MotionEvent;

    invoke-virtual {v0, v6}, Lc/d/b/a/e/a/ea2;->j(Landroid/view/MotionEvent;)Lc/d/b/a/e/a/fb2;

    move-result-object v6

    iget-object v10, v6, Lc/d/b/a/e/a/fb2;->b:Ljava/lang/Long;

    if-eqz v10, :cond_16

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    .line 29
    iget-boolean v10, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v10, :cond_15

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_15
    iget-object v10, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v10, Lc/d/b/a/e/a/wx0;

    invoke-static {v10, v13, v14}, Lc/d/b/a/e/a/wx0;->x(Lc/d/b/a/e/a/wx0;J)V

    .line 30
    :cond_16
    iget-object v10, v6, Lc/d/b/a/e/a/fb2;->c:Ljava/lang/Long;

    if-eqz v10, :cond_18

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    .line 31
    iget-boolean v10, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v10, :cond_17

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_17
    iget-object v10, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v10, Lc/d/b/a/e/a/wx0;

    invoke-static {v10, v13, v14}, Lc/d/b/a/e/a/wx0;->y(Lc/d/b/a/e/a/wx0;J)V

    .line 32
    :cond_18
    iget-object v10, v6, Lc/d/b/a/e/a/fb2;->d:Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    .line 33
    iget-boolean v10, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v10, :cond_19

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_19
    iget-object v10, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v10, Lc/d/b/a/e/a/wx0;

    invoke-static {v10, v13, v14}, Lc/d/b/a/e/a/wx0;->G(Lc/d/b/a/e/a/wx0;J)V

    .line 34
    iget-boolean v10, v0, Lc/d/b/a/e/a/z82;->s:Z

    if-eqz v10, :cond_2e

    iget-object v10, v6, Lc/d/b/a/e/a/fb2;->f:Ljava/lang/Long;

    if-eqz v10, :cond_1b

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    .line 35
    iget-boolean v10, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v10, :cond_1a

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1a
    iget-object v10, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v10, Lc/d/b/a/e/a/wx0;

    invoke-static {v10, v13, v14}, Lc/d/b/a/e/a/wx0;->z(Lc/d/b/a/e/a/wx0;J)V

    .line 36
    :cond_1b
    iget-object v10, v6, Lc/d/b/a/e/a/fb2;->e:Ljava/lang/Long;

    if-eqz v10, :cond_1d

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    .line 37
    iget-boolean v10, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v10, :cond_1c

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1c
    iget-object v10, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v10, Lc/d/b/a/e/a/wx0;

    invoke-static {v10, v13, v14}, Lc/d/b/a/e/a/wx0;->C(Lc/d/b/a/e/a/wx0;J)V

    .line 38
    :cond_1d
    iget-object v10, v6, Lc/d/b/a/e/a/fb2;->g:Ljava/lang/Long;

    if-eqz v10, :cond_20

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    cmp-long v10, v13, v11

    if-eqz v10, :cond_1e

    move-object v10, v1

    goto :goto_1

    :cond_1e
    move-object v10, v2

    .line 39
    :goto_1
    iget-boolean v13, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v13, :cond_1f

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1f
    iget-object v13, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v13, Lc/d/b/a/e/a/wx0;

    invoke-static {v13, v10}, Lc/d/b/a/e/a/wx0;->F(Lc/d/b/a/e/a/wx0;Lc/d/b/a/e/a/za1;)V

    .line 40
    :cond_20
    iget-wide v13, v0, Lc/d/b/a/e/a/z82;->e:J

    cmp-long v10, v13, v11

    if-lez v10, :cond_27

    iget-object v10, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    .line 41
    sget v15, Lc/d/b/a/e/a/gb2;->a:I

    if-eqz v10, :cond_21

    iget v10, v10, Landroid/util/DisplayMetrics;->density:F

    cmpl-float v9, v10, v9

    if-eqz v9, :cond_21

    goto :goto_2

    :cond_21
    move v4, v5

    :goto_2
    if-eqz v4, :cond_22

    .line 42
    iget-wide v9, v0, Lc/d/b/a/e/a/z82;->j:J

    long-to-double v9, v9

    long-to-double v13, v13

    div-double/2addr v9, v13

    invoke-static {v9, v10}, Ljava/lang/Math;->round(D)J

    move-result-wide v9

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    goto :goto_3

    :cond_22
    const/4 v4, 0x0

    :goto_3
    if-eqz v4, :cond_24

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    .line 43
    iget-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_23

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_23
    iget-object v4, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/wx0;

    invoke-static {v4, v9, v10}, Lc/d/b/a/e/a/wx0;->A(Lc/d/b/a/e/a/wx0;J)V

    goto :goto_4

    .line 44
    :cond_24
    iget-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_25

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_25
    iget-object v4, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/wx0;

    invoke-static {v4}, Lc/d/b/a/e/a/wx0;->B(Lc/d/b/a/e/a/wx0;)V

    .line 45
    :goto_4
    iget-wide v9, v0, Lc/d/b/a/e/a/z82;->i:J

    long-to-double v9, v9

    iget-wide v13, v0, Lc/d/b/a/e/a/z82;->e:J

    long-to-double v13, v13

    div-double/2addr v9, v13

    invoke-static {v9, v10}, Ljava/lang/Math;->round(D)J

    move-result-wide v9

    .line 46
    iget-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_26

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_26
    iget-object v4, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/wx0;

    invoke-static {v4, v9, v10}, Lc/d/b/a/e/a/wx0;->D(Lc/d/b/a/e/a/wx0;J)V

    .line 47
    :cond_27
    iget-object v4, v6, Lc/d/b/a/e/a/fb2;->j:Ljava/lang/Long;

    if-eqz v4, :cond_29

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    .line 48
    iget-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_28

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_28
    iget-object v4, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/wx0;

    invoke-static {v4, v9, v10}, Lc/d/b/a/e/a/wx0;->I(Lc/d/b/a/e/a/wx0;J)V

    .line 49
    :cond_29
    iget-object v4, v6, Lc/d/b/a/e/a/fb2;->k:Ljava/lang/Long;

    if-eqz v4, :cond_2b

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    .line 50
    iget-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_2a

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2a
    iget-object v4, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/wx0;

    invoke-static {v4, v9, v10}, Lc/d/b/a/e/a/wx0;->H(Lc/d/b/a/e/a/wx0;J)V

    .line 51
    :cond_2b
    iget-object v4, v6, Lc/d/b/a/e/a/fb2;->l:Ljava/lang/Long;

    if-eqz v4, :cond_2e

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    cmp-long v4, v9, v11

    if-eqz v4, :cond_2c

    goto :goto_5

    :cond_2c
    move-object v1, v2

    .line 52
    :goto_5
    iget-boolean v2, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_2d

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2d
    iget-object v2, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/wx0;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/wx0;->J(Lc/d/b/a/e/a/wx0;Lc/d/b/a/e/a/za1;)V
    :try_end_1
    .catch Lc/d/b/a/e/a/ua2; {:try_start_1 .. :try_end_1} :catch_1

    .line 53
    :catch_1
    :cond_2e
    iget-wide v1, v0, Lc/d/b/a/e/a/z82;->h:J

    cmp-long v4, v1, v11

    if-lez v4, :cond_30

    .line 54
    iget-boolean v4, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_2f

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_2f
    iget-object v4, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/wx0;

    invoke-static {v4, v1, v2}, Lc/d/b/a/e/a/wx0;->K(Lc/d/b/a/e/a/wx0;J)V

    .line 55
    :cond_30
    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/wx0;

    .line 56
    iget-boolean v2, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_31

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_31
    iget-object v2, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/w01;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/w01;->T(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/wx0;)V

    .line 57
    iget-wide v1, v0, Lc/d/b/a/e/a/z82;->d:J

    cmp-long v3, v1, v11

    if-lez v3, :cond_33

    .line 58
    iget-boolean v3, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_32

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_32
    iget-object v3, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/w01;

    invoke-static {v3, v1, v2}, Lc/d/b/a/e/a/w01;->H(Lc/d/b/a/e/a/w01;J)V

    .line 59
    :cond_33
    iget-wide v1, v0, Lc/d/b/a/e/a/z82;->e:J

    cmp-long v3, v1, v11

    if-lez v3, :cond_35

    .line 60
    iget-boolean v3, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_34

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_34
    iget-object v3, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/w01;

    invoke-static {v3, v1, v2}, Lc/d/b/a/e/a/w01;->G(Lc/d/b/a/e/a/w01;J)V

    .line 61
    :cond_35
    iget-wide v1, v0, Lc/d/b/a/e/a/z82;->f:J

    cmp-long v3, v1, v11

    if-lez v3, :cond_37

    .line 62
    iget-boolean v3, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_36

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_36
    iget-object v3, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/w01;

    invoke-static {v3, v1, v2}, Lc/d/b/a/e/a/w01;->F(Lc/d/b/a/e/a/w01;J)V

    .line 63
    :cond_37
    iget-wide v1, v0, Lc/d/b/a/e/a/z82;->g:J

    cmp-long v3, v1, v11

    if-lez v3, :cond_39

    .line 64
    iget-boolean v3, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_38

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_38
    iget-object v3, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/w01;

    invoke-static {v3, v1, v2}, Lc/d/b/a/e/a/w01;->I(Lc/d/b/a/e/a/w01;J)V

    .line 65
    :cond_39
    :try_start_2
    iget-object v1, v0, Lc/d/b/a/e/a/z82;->c:Ljava/util/LinkedList;

    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-lez v1, :cond_3f

    .line 66
    iget-boolean v2, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_3a

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3a
    iget-object v2, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/w01;

    invoke-static {v2}, Lc/d/b/a/e/a/w01;->V(Lc/d/b/a/e/a/w01;)V

    move v2, v5

    :goto_6
    if-ge v2, v1, :cond_3f

    .line 67
    sget-object v3, Lc/d/b/a/e/a/z82;->u:Lc/d/b/a/e/a/eb2;

    iget-object v4, v0, Lc/d/b/a/e/a/z82;->c:Ljava/util/LinkedList;

    invoke-virtual {v4, v2}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/MotionEvent;

    iget-object v6, v0, Lc/d/b/a/e/a/z82;->t:Landroid/util/DisplayMetrics;

    invoke-static {v3, v4, v6}, Lc/d/b/a/e/a/ea2;->m(Lc/d/b/a/e/a/eb2;Landroid/view/MotionEvent;Landroid/util/DisplayMetrics;)Lc/d/b/a/e/a/fb2;

    move-result-object v3

    invoke-static {}, Lc/d/b/a/e/a/wx0;->v()Lc/d/b/a/e/a/xw0;

    move-result-object v4

    iget-object v6, v3, Lc/d/b/a/e/a/fb2;->b:Ljava/lang/Long;

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    .line 68
    iget-boolean v6, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_3b

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3b
    iget-object v6, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/wx0;

    invoke-static {v6, v9, v10}, Lc/d/b/a/e/a/wx0;->x(Lc/d/b/a/e/a/wx0;J)V

    .line 69
    iget-object v3, v3, Lc/d/b/a/e/a/fb2;->c:Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    .line 70
    iget-boolean v3, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_3c

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3c
    iget-object v3, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/wx0;

    invoke-static {v3, v9, v10}, Lc/d/b/a/e/a/wx0;->y(Lc/d/b/a/e/a/wx0;J)V

    .line 71
    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/wx0;

    .line 72
    iget-boolean v4, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_3d

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3d
    iget-object v4, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/w01;

    invoke-static {v4, v3}, Lc/d/b/a/e/a/w01;->U(Lc/d/b/a/e/a/w01;Lc/d/b/a/e/a/wx0;)V
    :try_end_2
    .catch Lc/d/b/a/e/a/ua2; {:try_start_2 .. :try_end_2} :catch_2

    add-int/lit8 v2, v2, 0x1

    goto :goto_6

    .line 73
    :catch_2
    iget-boolean v1, v8, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_3e

    invoke-virtual/range {p2 .. p2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v8, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3e
    iget-object v1, v8, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1}, Lc/d/b/a/e/a/w01;->V(Lc/d/b/a/e/a/w01;)V

    .line 74
    :cond_3f
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 75
    iget-object v1, v7, Lc/d/b/a/e/a/eb2;->b:Ljava/util/concurrent/ExecutorService;

    if-nez v1, :cond_40

    goto/16 :goto_7

    .line 76
    :cond_40
    invoke-virtual/range {p1 .. p1}, Lc/d/b/a/e/a/eb2;->d()I

    move-result v10

    new-instance v1, Lc/d/b/a/e/a/tb2;

    invoke-direct {v1, v7, v8}, Lc/d/b/a/e/a/tb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/yb2;

    invoke-direct {v1, v7, v8, v10}, Lc/d/b/a/e/a/yb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v11, Lc/d/b/a/e/a/rb2;

    sget-wide v4, Lc/d/b/a/e/a/ea2;->F:J

    move-object v1, v11

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move v6, v10

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/rb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;JI)V

    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/qb2;

    invoke-direct {v1, v7, v8, v10}, Lc/d/b/a/e/a/qb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/xb2;

    invoke-direct {v1, v7, v8, v10}, Lc/d/b/a/e/a/xb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/zb2;

    invoke-direct {v1, v7, v8, v10}, Lc/d/b/a/e/a/zb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/ub2;

    invoke-direct {v1, v7, v8, v10}, Lc/d/b/a/e/a/ub2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/pb2;

    invoke-direct {v1, v7, v8, v10}, Lc/d/b/a/e/a/pb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/hc2;

    invoke-direct {v1, v7, v8, v10}, Lc/d/b/a/e/a/hc2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/mb2;

    invoke-direct {v1, v7, v8, v10}, Lc/d/b/a/e/a/mb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/ec2;

    invoke-direct {v1, v7, v8, v10}, Lc/d/b/a/e/a/ec2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/dc2;

    new-instance v2, Ljava/lang/Throwable;

    invoke-direct {v2}, Ljava/lang/Throwable;-><init>()V

    invoke-virtual {v2}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object v2

    invoke-direct {v1, v7, v8, v10, v2}, Lc/d/b/a/e/a/dc2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I[Ljava/lang/StackTraceElement;)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/ic2;

    move-object/from16 v5, p3

    invoke-direct {v1, v7, v8, v10, v5}, Lc/d/b/a/e/a/ic2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;ILandroid/view/View;)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v1, Lc/d/b/a/e/a/cc2;

    invoke-direct {v1, v7, v8, v10}, Lc/d/b/a/e/a/cc2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v1, Lc/d/b/a/e/a/w2;->q1:Lc/d/b/a/e/a/o2;

    .line 77
    sget-object v11, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v11, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 78
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_41

    new-instance v12, Lc/d/b/a/e/a/lb2;

    move-object v1, v12

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move v4, v10

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/lb2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;ILandroid/view/View;Landroid/app/Activity;)V

    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_41
    if-eqz p5, :cond_42

    sget-object v1, Lc/d/b/a/e/a/w2;->s1:Lc/d/b/a/e/a/o2;

    .line 79
    iget-object v2, v11, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 80
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_42

    new-instance v1, Lc/d/b/a/e/a/fc2;

    iget-object v2, v0, Lc/d/b/a/e/a/ea2;->x:Lc/d/b/a/e/a/kb2;

    invoke-direct {v1, v7, v8, v10, v2}, Lc/d/b/a/e/a/fc2;-><init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;ILc/d/b/a/e/a/kb2;)V

    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_42
    :goto_7
    move-object v1, v9

    :goto_8
    invoke-static {v1}, Lc/d/b/a/e/a/ea2;->p(Ljava/util/List;)V

    return-void
.end method
