.class public Lcom/google/android/gms/ads/nativead/MediaView;
.super Landroid/widget/FrameLayout;
.source ""


# instance fields
.field public b:Lc/d/b/a/a/m;

.field public c:Z

.field public d:Lc/d/b/a/a/y/d;

.field public e:Landroid/widget/ImageView$ScaleType;

.field public f:Z

.field public g:Lc/d/b/a/e/a/a5;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method


# virtual methods
.method public setImageScaleType(Landroid/widget/ImageView$ScaleType;)V
    .locals 1
    .param p1    # Landroid/widget/ImageView$ScaleType;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/google/android/gms/ads/nativead/MediaView;->f:Z

    iput-object p1, p0, Lcom/google/android/gms/ads/nativead/MediaView;->e:Landroid/widget/ImageView$ScaleType;

    iget-object v0, p0, Lcom/google/android/gms/ads/nativead/MediaView;->g:Lc/d/b/a/e/a/a5;

    if-eqz v0, :cond_0

    check-cast v0, Lc/d/b/a/a/y/e;

    invoke-virtual {v0, p1}, Lc/d/b/a/a/y/e;->a(Landroid/widget/ImageView$ScaleType;)V

    :cond_0
    return-void
.end method

.method public setMediaContent(Lc/d/b/a/a/m;)V
    .locals 1
    .param p1    # Lc/d/b/a/a/m;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/google/android/gms/ads/nativead/MediaView;->c:Z

    iput-object p1, p0, Lcom/google/android/gms/ads/nativead/MediaView;->b:Lc/d/b/a/a/m;

    iget-object v0, p0, Lcom/google/android/gms/ads/nativead/MediaView;->d:Lc/d/b/a/a/y/d;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lc/d/b/a/a/y/d;->a(Lc/d/b/a/a/m;)V

    :cond_0
    return-void
.end method
