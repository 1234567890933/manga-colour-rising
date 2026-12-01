.class public final Lc/d/b/a/e/a/k4;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Lc/d/b/a/e/a/v3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/v3<",
            "Ljava/lang/Boolean;",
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
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    const-string v0, "gads:adapter_initialization:red_button"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lc/d/b/a/e/a/v3;->a(Ljava/lang/String;Z)Lc/d/b/a/e/a/v3;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/k4;->a:Lc/d/b/a/e/a/v3;

    const-string v0, "gads:adaptive_banner:fail_invalid_ad_size"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lc/d/b/a/e/a/v3;->a(Ljava/lang/String;Z)Lc/d/b/a/e/a/v3;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/k4;->b:Lc/d/b/a/e/a/v3;

    const-string v0, "gads:sdk_use_dynamic_module"

    invoke-static {v0, v1}, Lc/d/b/a/e/a/v3;->a(Ljava/lang/String;Z)Lc/d/b/a/e/a/v3;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/k4;->c:Lc/d/b/a/e/a/v3;

    return-void
.end method
