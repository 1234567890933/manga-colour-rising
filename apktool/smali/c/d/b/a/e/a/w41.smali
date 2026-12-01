.class public final synthetic Lc/d/b/a/e/a/w41;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/x41;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/x41;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/w41;->a:Lc/d/b/a/e/a/x41;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 10

    iget-object v0, p0, Lc/d/b/a/e/a/w41;->a:Lc/d/b/a/e/a/x41;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/x41;->b:Landroid/content/Context;

    const-string v1, "audio"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioManager;

    invoke-virtual {v0}, Landroid/media/AudioManager;->getMode()I

    move-result v2

    invoke-virtual {v0}, Landroid/media/AudioManager;->isMusicActive()Z

    move-result v3

    invoke-virtual {v0}, Landroid/media/AudioManager;->isSpeakerphoneOn()Z

    move-result v4

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v5

    invoke-virtual {v0}, Landroid/media/AudioManager;->getRingerMode()I

    move-result v6

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v7

    .line 2
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->h:Lc/d/b/a/a/v/b/e;

    .line 3
    invoke-virtual {v1}, Lc/d/b/a/a/v/b/e;->a()F

    move-result v8

    .line 4
    iget-object v0, v0, Lc/d/b/a/a/v/u;->h:Lc/d/b/a/a/v/b/e;

    .line 5
    invoke-virtual {v0}, Lc/d/b/a/a/v/b/e;->b()Z

    move-result v9

    new-instance v0, Lc/d/b/a/e/a/y41;

    move-object v1, v0

    invoke-direct/range {v1 .. v9}, Lc/d/b/a/e/a/y41;-><init>(IZZIIIFZ)V

    return-object v0
.end method
