.class public Lc/d/b/b/s/h$a;
.super Lc/d/b/b/y/g;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/b/s/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(Lc/d/b/b/y/j;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/b/y/g;-><init>(Lc/d/b/b/y/j;)V

    return-void
.end method


# virtual methods
.method public isStateful()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
