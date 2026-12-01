.class public final Lc/d/b/a/e/d/u4$a;
.super Lc/d/b/a/e/d/p3;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/e/d/u4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lc/d/b/a/e/d/u4<",
        "TT;*>;>",
        "Lc/d/b/a/e/d/p3<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/u4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    invoke-direct {p0}, Lc/d/b/a/e/d/p3;-><init>()V

    return-void
.end method
