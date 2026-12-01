.class public Lc/d/b/b/v/c;
.super Lc/d/b/b/v/d;
.source ""


# instance fields
.field public final synthetic a:Landroid/text/TextPaint;

.field public final synthetic b:Lc/d/b/b/v/d;

.field public final synthetic c:Lc/d/b/b/v/b;


# direct methods
.method public constructor <init>(Lc/d/b/b/v/b;Landroid/text/TextPaint;Lc/d/b/b/v/d;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/v/c;->c:Lc/d/b/b/v/b;

    iput-object p2, p0, Lc/d/b/b/v/c;->a:Landroid/text/TextPaint;

    iput-object p3, p0, Lc/d/b/b/v/c;->b:Lc/d/b/b/v/d;

    invoke-direct {p0}, Lc/d/b/b/v/d;-><init>()V

    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 1

    iget-object v0, p0, Lc/d/b/b/v/c;->b:Lc/d/b/b/v/d;

    invoke-virtual {v0, p1}, Lc/d/b/b/v/d;->a(I)V

    return-void
.end method

.method public b(Landroid/graphics/Typeface;Z)V
    .locals 2

    iget-object v0, p0, Lc/d/b/b/v/c;->c:Lc/d/b/b/v/b;

    iget-object v1, p0, Lc/d/b/b/v/c;->a:Landroid/text/TextPaint;

    invoke-virtual {v0, v1, p1}, Lc/d/b/b/v/b;->d(Landroid/text/TextPaint;Landroid/graphics/Typeface;)V

    iget-object v0, p0, Lc/d/b/b/v/c;->b:Lc/d/b/b/v/d;

    invoke-virtual {v0, p1, p2}, Lc/d/b/b/v/d;->b(Landroid/graphics/Typeface;Z)V

    return-void
.end method
