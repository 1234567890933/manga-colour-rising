.class public Lc/d/b/b/s/e$d;
.super Lc/d/b/b/s/e$h;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/b/s/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic e:Lc/d/b/b/s/e;


# direct methods
.method public constructor <init>(Lc/d/b/b/s/e;)V
    .locals 1

    iput-object p1, p0, Lc/d/b/b/s/e$d;->e:Lc/d/b/b/s/e;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lc/d/b/b/s/e$h;-><init>(Lc/d/b/b/s/e;Lc/d/b/b/s/c;)V

    return-void
.end method


# virtual methods
.method public a()F
    .locals 2

    iget-object v0, p0, Lc/d/b/b/s/e$d;->e:Lc/d/b/b/s/e;

    iget v1, v0, Lc/d/b/b/s/e;->h:F

    iget v0, v0, Lc/d/b/b/s/e;->j:F

    add-float/2addr v1, v0

    return v1
.end method
