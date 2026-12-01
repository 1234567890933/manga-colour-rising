.class public Lc/d/b/b/v/b$a;
.super Lb/i/c/b/h$a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/b/b/v/b;->b(Landroid/content/Context;Lc/d/b/b/v/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/b/v/d;

.field public final synthetic b:Lc/d/b/b/v/b;


# direct methods
.method public constructor <init>(Lc/d/b/b/v/b;Lc/d/b/b/v/d;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/v/b$a;->b:Lc/d/b/b/v/b;

    iput-object p2, p0, Lc/d/b/b/v/b$a;->a:Lc/d/b/b/v/d;

    invoke-direct {p0}, Lb/i/c/b/h$a;-><init>()V

    return-void
.end method


# virtual methods
.method public d(I)V
    .locals 2

    iget-object v0, p0, Lc/d/b/b/v/b$a;->b:Lc/d/b/b/v/b;

    const/4 v1, 0x1

    .line 1
    iput-boolean v1, v0, Lc/d/b/b/v/b;->m:Z

    .line 2
    iget-object v0, p0, Lc/d/b/b/v/b$a;->a:Lc/d/b/b/v/d;

    invoke-virtual {v0, p1}, Lc/d/b/b/v/d;->a(I)V

    return-void
.end method

.method public e(Landroid/graphics/Typeface;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/b/v/b$a;->b:Lc/d/b/b/v/b;

    iget v1, v0, Lc/d/b/b/v/b;->d:I

    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p1

    .line 1
    iput-object p1, v0, Lc/d/b/b/v/b;->n:Landroid/graphics/Typeface;

    .line 2
    iget-object p1, p0, Lc/d/b/b/v/b$a;->b:Lc/d/b/b/v/b;

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p1, Lc/d/b/b/v/b;->m:Z

    .line 4
    iget-object v0, p0, Lc/d/b/b/v/b$a;->a:Lc/d/b/b/v/d;

    .line 5
    iget-object p1, p1, Lc/d/b/b/v/b;->n:Landroid/graphics/Typeface;

    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1}, Lc/d/b/b/v/d;->b(Landroid/graphics/Typeface;Z)V

    return-void
.end method
