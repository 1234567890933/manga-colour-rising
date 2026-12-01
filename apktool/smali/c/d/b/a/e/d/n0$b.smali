.class public final Lc/d/b/a/e/d/n0$b;
.super Lc/d/b/a/e/d/u4$b;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/f6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/e/d/n0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/d/u4$b<",
        "Lc/d/b/a/e/d/n0;",
        "Lc/d/b/a/e/d/n0$b;",
        ">;",
        "Lc/d/b/a/e/d/f6;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/q0;)V
    .locals 0

    .line 1
    invoke-static {}, Lc/d/b/a/e/d/n0;->C()Lc/d/b/a/e/d/n0;

    move-result-object p1

    invoke-direct {p0, p1}, Lc/d/b/a/e/d/u4$b;-><init>(Lc/d/b/a/e/d/u4;)V

    return-void
.end method
