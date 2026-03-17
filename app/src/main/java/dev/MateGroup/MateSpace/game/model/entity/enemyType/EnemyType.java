package dev.MateGroup.MateSpace.game.model.entity.enemyType;

import android.graphics.Path;

public enum EnemyType
{
    SPACE_1
    {
        @Override
        public Path createPath(float posX, float posY, float size)
        {
            Path path = new Path();
            path.moveTo(posX       , posY - size);
            path.lineTo(posX + size, posY       );
            path.lineTo(posX       , posY + size);
            path.lineTo(posX - size, posY       );
            path.close();
            return path;
        }

        @Override
        public boolean containsPoint(float x, float y, float posX, float posY, float size)
        {
            float dx = x - posX;
            float dy = y - posY;
            return Math.sqrt(dx * dx + dy * dy) <= size;
        }
    },

    ASTEROIDE
    {
        @Override
        public Path createPath(float posX, float posY, float size)
        {
            Path path = new Path();
            path.addCircle(posX, posY, size, Path.Direction.CW);
            return path;
        }

        @Override
        public boolean containsPoint(float x, float y, float posX, float posY, float size)
        {
            float dx = x - posX;
            float dy = y - posY;
            return Math.sqrt(dx * dx + dy * dy) <= size;
        }
    };

    public abstract Path    createPath   (float posX, float posY, float size);
    public abstract boolean containsPoint(float x, float y, float posX, float posY, float size);
}