.class public final Lc/d/b/a/e/a/a4;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Lc/d/b/a/e/a/v3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/v3<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Lc/d/b/a/e/a/v3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/v3<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Lc/d/b/a/e/a/v3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/v3<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Lc/d/b/a/e/a/v3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/v3<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:Lc/d/b/a/e/a/v3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/v3<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:Lc/d/b/a/e/a/v3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/v3<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 5

    const-string v0, "gads:content_age_weight"

    const-wide/16 v1, 0x1

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/v3;->b(Ljava/lang/String;J)Lc/d/b/a/e/a/v3;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/a4;->a:Lc/d/b/a/e/a/v3;

    const-string v0, "gads:enable_content_fetching"

    const/4 v3, 0x1

    invoke-static {v0, v3}, Lc/d/b/a/e/a/v3;->a(Ljava/lang/String;Z)Lc/d/b/a/e/a/v3;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/a4;->b:Lc/d/b/a/e/a/v3;

    const-string v0, "gads:fingerprint_number"

    const-wide/16 v3, 0xa

    invoke-static {v0, v3, v4}, Lc/d/b/a/e/a/v3;->b(Ljava/lang/String;J)Lc/d/b/a/e/a/v3;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/a4;->c:Lc/d/b/a/e/a/v3;

    const-string v0, "gads:content_length_weight"

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/v3;->b(Ljava/lang/String;J)Lc/d/b/a/e/a/v3;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/a4;->d:Lc/d/b/a/e/a/v3;

    const-string v0, "gads:min_content_len"

    const-wide/16 v1, 0xb

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/v3;->b(Ljava/lang/String;J)Lc/d/b/a/e/a/v3;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/a4;->e:Lc/d/b/a/e/a/v3;

    const-string v0, "gads:sleep_sec"

    invoke-static {v0, v3, v4}, Lc/d/b/a/e/a/v3;->b(Ljava/lang/String;J)Lc/d/b/a/e/a/v3;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/a4;->f:Lc/d/b/a/e/a/v3;

    return-void
.end method
