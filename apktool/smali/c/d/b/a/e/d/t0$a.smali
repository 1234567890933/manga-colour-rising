.class public final Lc/d/b/a/e/d/t0$a;
.super Lc/d/b/a/e/d/u4$b;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/f6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/e/d/t0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/d/u4$b<",
        "Lc/d/b/a/e/d/t0;",
        "Lc/d/b/a/e/d/t0$a;",
        ">;",
        "Lc/d/b/a/e/d/f6;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-static {}, Lc/d/b/a/e/d/t0;->x()Lc/d/b/a/e/d/t0;

    move-result-object v0

    invoke-direct {p0, v0}, Lc/d/b/a/e/d/u4$b;-><init>(Lc/d/b/a/e/d/u4;)V

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/d/x0;)V
    .locals 0

    .line 1
    invoke-static {}, Lc/d/b/a/e/d/t0;->x()Lc/d/b/a/e/d/t0;

    move-result-object p1

    invoke-direct {p0, p1}, Lc/d/b/a/e/d/u4$b;-><init>(Lc/d/b/a/e/d/u4;)V

    return-void
.end method


# virtual methods
.method public final k()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/t0;

    invoke-virtual {v0}, Lc/d/b/a/e/d/t0;->r()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final l()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/d/u4$b;->c:Lc/d/b/a/e/d/u4;

    check-cast v0, Lc/d/b/a/e/d/t0;

    invoke-virtual {v0}, Lc/d/b/a/e/d/t0;->w()I

    move-result v0

    return v0
.end method
