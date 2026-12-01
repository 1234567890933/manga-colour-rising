.class public final Lc/d/b/a/e/a/p4;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Lc/d/b/a/e/a/v3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/v3<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    const-string v0, "gads:pan:experiment_id"

    const-string v1, ""

    invoke-static {v0, v1}, Lc/d/b/a/e/a/v3;->c(Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/e/a/v3;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/p4;->a:Lc/d/b/a/e/a/v3;

    return-void
.end method
